package ru.mirea.magic.backend.tests.services;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import ru.mirea.magic.backend.models.GameLobbyDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.io.IOException;
import java.net.InetAddress;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Order(3)
public class GameLobbyServiceTests extends MagicProjectBackendTestBase {

    @Test
    void createAndFindLobbyTest() {
        try {
            log.info("✅ Проверка создания лобби");

            InetAddress localHost = InetAddress.getLocalHost();

            GameLobbyDto gameLobbyDto = new GameLobbyDto();
            gameLobbyDto.setServerId(localHost);
            gameLobbyDto.setAccountEmail("kseoni4@gmail.com");

            UUID gameLobbyUUID = gameLobbyService.createGameLobby(gameLobbyDto);

            assertNotNull(gameLobbyUUID, "❌UUID лобби не должен быть null!");

            GameLobbyDto lobbyById = gameLobbyService.findLobbyById(gameLobbyUUID);

            assertNotNull(lobbyById, "❌ Созданное лобби не найдено!");

            assertEquals(localHost, lobbyById.getServerId(), "❌ IP-адрес созданного лобби не совпадает с тестовым значением");

            assertEquals("kseoni4@gmail.com", lobbyById.getAccountEmail(), "❌ email созданного лобби не совпадает с тестовым значением");

            log.info("✅ Тест проверки создания лобби пройден");

        } catch (IOException e){
            log.error("❌ Что-то пошло не так в тесте: {}", e.getMessage());
        }
    }

}
