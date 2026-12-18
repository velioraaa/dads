package ru.mirea.magic.backend.tests.services;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ResourceUtils;
import org.springframework.web.client.HttpClientErrorException;
import ru.mirea.magic.backend.models.CardEntityDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;
import ru.mirea.magic.backend.tests.scryfall.ScryfallCardDto;
import ru.mirea.magic.backend.tests.scryfall.ScryfallClient;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Order(2)
class CardServiceTests extends MagicProjectBackendTestBase {

    private final String existingCard = "Astarion, The Decadent_";

    @Autowired
    private ScryfallClient scryfallClient;

    @Test
    void findCardByNameTest(){
        log.info("🔄Тест поиска карты по имени");

        log.info("{}", postgres.getDatabaseName());

        CardEntityDto cardByName = cardService.findCardByName(existingCard);

        assertNotNull(cardByName, "❌Карта по имени не найдена");

        //assertEquals(existingCard, cardByName.getName(), "❌Имя требуемой и найденной карты не совпадают");

        log.info("✅Тест поиска карты по названию пройден");
    }

    @Test
    void findCardByIdTest() throws IOException {
        log.info("🔄Тест поиска карты по UUID");

        File file = ResourceUtils.getFile("classpath:astarion_uuid.txt");

        try (FileReader fileReader = new FileReader(file);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            String uuid = bufferedReader.readLine();

            UUID cardId = UUID.fromString(uuid);

            CardEntityDto cardById = cardService.findCardById(cardId);

            assertNotNull(cardById, "❌Карта по ID %s не найдена".formatted(cardId));

            assertEquals(existingCard, cardById.getName(),"❌Имя требуемой и найденной карты не совпадают");

            log.info("✅Тест поиска карты по ID пройден");
        }
    }

    @Test
    void findAllCardsTest(){
        log.info("🔄Тест проверки количества карт");

        int size = cardService.findAll().size();

        log.info("Общее количество карт в базе: {}", size);

        assertTrue(size > 1, "❌Карт в базе должно быть больше 1-ой (проверьте миграцию)");

        log.info("✅Тест поиска всех карт пройден");
    }

    @Test
    void createAndFindCardTest(){
        log.info("🔄Тест получения и обновления карты");

        CardEntityDto testCardForUpdate = cardService.findCardByName("Astarion, The Decadent_");

        testCardForUpdate.setName("Test-Card");
        testCardForUpdate.setCardType("Creature");
        testCardForUpdate.setManaCost("{1}{W}{B}{R}{U}{G}");
        testCardForUpdate.setPower(1);
        testCardForUpdate.setToughness(1);
        testCardForUpdate.setOracleText("[This is a testing card]");
        testCardForUpdate.setSetTitle("Test");
        testCardForUpdate.setAbilities(List.of(Map.of("ability", "test-ability")));
        testCardForUpdate.setEquipment(List.of(Map.of("weapon", "test-weapon")));
        testCardForUpdate.setInventory(List.of(Map.of("potion", "test-potion")));

        assertDoesNotThrow(() -> {
            CardEntityDto cardEntityDto = cardService.updateCard(testCardForUpdate);

            assertEquals(testCardForUpdate.getName().toLowerCase(Locale.ROOT),
                    cardEntityDto.getName().toLowerCase(Locale.ROOT),
                    "❌Ошибка сравнения карт");

            cardEntityDto.setName("Astarion, The Decadent_");

            cardService.updateCard(cardEntityDto);
        }, "❌Ошибка при обновлении карты");

        log.info("✅Тест пройден");
    }

    @SneakyThrows
    @Test
    void findCardInScryfall(){
        log.info("🔄Тест верификации карты в сервисе Scryfall");

        ScryfallCardDto scryfallCardDto = scryfallClient.validateCard(existingCard);

        log.info("🔄Найденная карта в базе Scryfall {}", scryfallCardDto.toString());

        log.info("🔄Достаём карту из локальной базы");

        assertDoesNotThrow(() -> {
            CardEntityDto cardByName = cardService.findCardByName(existingCard);

            log.info("🔄Сравнение по базовым параметрам");

            assertEquals(scryfallCardDto.getName().concat("_").toLowerCase(Locale.ROOT), cardByName.getName().toLowerCase(Locale.ROOT));
            assertEquals(scryfallCardDto.getManaCost().toLowerCase(Locale.ROOT), cardByName.getManaCost().toLowerCase(Locale.ROOT));
            assertEquals(scryfallCardDto.getTypeLine().toLowerCase(Locale.ROOT), cardByName.getCardType().toLowerCase(Locale.ROOT));
        },"❌ Ошибка поиска карты %s".formatted(existingCard));

        log.info("✅Тест верификации карты пройден");
    }

    @SneakyThrows
        //@Test
    void checkAllCardsInScryfall() {
        log.info("🔄Тестирование корректного названия карт в базе");

        List<CardEntityDto> cards = cardService.findAll()
                .stream()
                .toList();

        boolean allValid = true;

        int timeout = 610;

        for (CardEntityDto card : cards) {

            TimeUnit.MILLISECONDS.sleep(timeout);

            try {

                ScryfallCardDto scryfallCardDto = scryfallClient.validateCard(card.getName());

                if(scryfallCardDto == null) {
                    log.error("❌ карта {} не найдена в базе данных, проверьте название", card.getName());
                    allValid = false;
                    continue;
                }

                timeout = 610;

            } catch (HttpClientErrorException e){
                timeout = 60_280;
                log.info("🔄Слишком много запросов к Scryfall, ожидаем 60 секунд...");
                continue;
            }

            log.info("✅Карта {} корректна", card.getName());
        }

        assertTrue(allValid, "❌ Одна или несколько карт в базе некорректны");

        log.info("✅Все карты в базе корректны");
    }

}
