package ru.mirea.magic.backend.tests.scryfall;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Service
@Slf4j
public class ScryfallClient {

    private final RestTemplate restTemplate;
    private static final String BASE_URL = "https://api.scryfall.com/cards/named";

    public ScryfallClient() {
        this.restTemplate = new RestTemplate();
    }

    public ScryfallCardDto validateCard(String cardName) {
        if (cardName == null || cardName.trim().isEmpty()) {
            log.warn("Card name is null or empty");
            return null;
        }

        try {
            String url = String.format("%s?fuzzy=%s", BASE_URL, "\""+cardName+"\"");

            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<ScryfallResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    ScryfallResponse.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return mapToDto(response.getBody());
            }

            if(response.getStatusCode().is4xxClientError()) {
                log.warn("Scryfall API returned non-success status: {}", response.getStatusCode());
                log.info("Use url to find card: {}", url);
                log.info("Http entity {}",entity);
            }

        } catch (HttpClientErrorException e) {
            log.error(e.getMessage());

            if (e.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS){
                throw new HttpClientErrorException(HttpStatusCode.valueOf(429));
            }

            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                log.info("Card '{}' not found in Scryfall database", cardName);
            }

            else {
                log.error("HTTP error while validating card '{}': {}", cardName, e.getMessage());
            }
        } catch (RuntimeException e) {
            log.error("Unexpected error while validating card '{}': {}", cardName, e.getMessage(), e);
        }
        return null;
    }

    private ScryfallCardDto mapToDto(ScryfallResponse response) {
        ScryfallCardDto dto = new ScryfallCardDto();
        dto.setName(response.getName());
        dto.setOracleText(response.getOracleText());
        dto.setTypeLine(response.getTypeLine());
        dto.setCmc(response.getCmc());
        dto.setColors(response.getColors());
        dto.setColorIdentity(response.getColorIdentity());
        dto.setSet(response.getSet());
        dto.setCollectorNumber(response.getCollectorNumber());
        dto.setRarity(response.getRarity());
        dto.setImageUrl(String.valueOf(response.getImageUris().get("png")));
        dto.setManaCost(response.getManaCost());
        return dto;
    }
}
