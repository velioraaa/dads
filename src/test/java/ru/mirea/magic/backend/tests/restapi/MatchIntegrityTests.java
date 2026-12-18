package ru.mirea.magic.backend.tests.restapi;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.springframework.http.MediaType;
import ru.mirea.magic.backend.models.GameLobbyDto;
import ru.mirea.magic.backend.models.StudentEntityDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.net.InetAddress;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Order(6)
public class MatchIntegrityTests extends MagicProjectBackendTestBase {

    @Test
    @SneakyThrows
    void createMatchTest(){
        log.info("🔄 Тест эндпоинта POST /api/v1/matches");

        GameLobbyDto requestDto = new GameLobbyDto(
                null,
                InetAddress.getByName("192.168.1.100"),
                "kseoni4@gmail.com"
        );

        UUID gameLobbyId = gameLobbyService.createGameLobby(requestDto);

        requestDto.setId(gameLobbyId);

        log.info("requestDto {}", requestDto);

        mockMvc.perform(post("/api/v1/matches")
                .contentType(MediaType.APPLICATION_JSON)
                .content(asJsonString(requestDto)))
                .andExpect(status().isCreated());

        log.info("✅ Проверка эндпоинта POST /api/v1/matches пройдена");
    }

    @Test
    @SneakyThrows
    void endMatchTest(){
        log.info("🔄 Тест эндпоинта PUT /api/v1/matches/{matchId}/end");

        StudentEntityDto studentEntityDto = studentService.findByUsername("Kseno");

        mockMvc.perform(put("/api/v1/matches/%s/end".formatted(1))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(studentEntityDto)))
                .andExpect(status().isOk());

        log.info("✅ Проверка эндпоинта PUT /api/v1/matches/{matchId}/end пройдена");
    }

}
