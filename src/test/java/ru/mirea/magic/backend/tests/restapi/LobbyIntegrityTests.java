package ru.mirea.magic.backend.tests.restapi;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.*;
import org.springframework.http.MediaType;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.util.Map;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Order(5)
class LobbyIntegrityTests extends MagicProjectBackendTestBase {

    private static UUID lobbyId;

    @Test
    @Order(0)
    void createLobby_shouldReturnId() throws Exception {
        log.info("🔄Проверка эндпоинта POST /api/v1/lobbies");

        String uuid = mockMvc.perform(
                        post("/api/v1/lobbies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(
                                Map.of("serverId", "192.168.1.100",
                                "accountEmail","kseoni4@gmail.com")
                        ))
                )
                .andExpect(status().isCreated())
                .andExpect(content().string(Matchers.matchesPattern("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")))
                .andReturn().getResponse().getContentAsString().replace("\"", "");

        log.info(uuid);

        lobbyId = UUID.fromString(uuid);

        log.info("✅ Тест эндпоинта POST /api/v1/lobbies пройден");
    }

    @SneakyThrows
    @Test
    @Order(1)
    void findLobbyById(){
        log.info("🔄Проверка эндпоинта GET /api/v1/lobbies/{id}");

        mockMvc.perform(get("/api/v1/lobbies/%s".formatted(lobbyId.toString()))
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));


        log.info("✅ Тест эндпоинта GET /api/v1/lobbies/{id} пройден");
    }

    @SneakyThrows
    @Test
    @Order(2)
    void getAllLobbies() {
        log.info("🔄Проверка эндпоинта GET /api/v1/lobbies");
        String lobbies = mockMvc.perform(get("/api/v1/lobbies"))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();

        log.info("lobbies {}", lobbies);

        log.info("✅ Тест эндпоинта GET /api/v1/lobbies пройден");
    }

    @SneakyThrows
    @Test
    @Order(3)
    void deleteLobbyById(){
        log.info("🔄Проверка эндпоинта DELETE /api/v1/lobbies/{id}");

        Assertions.assertDoesNotThrow(() -> {
            mockMvc.perform(delete("/api/v1/lobbies/%s".formatted(lobbyId.toString())))
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk());

            mockMvc.perform(get("/api/v1/lobbies/%s".formatted(lobbyId.toString()))
                            .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                    .andExpect(status().is4xxClientError());
        }, "❌ Ошибка проверки эндпоинта /api/v1/lobbies/%s".formatted(lobbyId));



        log.info("✅ Тест эндпоинта DELETE /api/v1/lobbies/{id} пройден");
    }
}
