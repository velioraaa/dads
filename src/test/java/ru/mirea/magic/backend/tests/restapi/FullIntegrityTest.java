package ru.mirea.magic.backend.tests.restapi;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.*;
import org.springframework.http.MediaType;
import ru.mirea.magic.backend.models.AccountDto;
import ru.mirea.magic.backend.models.AccountRegisterMessage;
import ru.mirea.magic.backend.models.GameLobbyDto;
import ru.mirea.magic.backend.models.StudentEntityDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.net.InetAddress;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Order(8)
public class FullIntegrityTest extends MagicProjectBackendTestBase {

    private static AccountDto accountDto;
    private static StudentEntityDto studentEntityDto;
    private static UUID lobbyId;
    private static int matchId;

    @Test
    @Order(1)
    @SneakyThrows
    void start_createAccountTest(){
        log.info("🔄 Тест создания аккаунта");

        AccountRegisterMessage accountRegisterMessage = new AccountRegisterMessage(
                "integrity-test-user@magic.com",
                "password-for-hash"
        );

        String jsonContent = mockMvc.perform(post("/api/v1/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(accountRegisterMessage)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn().getResponse().getContentAsString();

        assertNotNull(jsonContent);

        accountDto = objectMapper.createParser(jsonContent).readValueAs(AccountDto.class);

        assertNotNull(accountDto.getId());

        log.info("✅ Тест пройден (1/5)");
    }

    @Test
    @Order(2)
    @SneakyThrows
    void createStudentByAccountTest(){
        log.info("🔄 Тест создания студента по аккаунту");

        StudentEntityDto studentEntityDtoForCreate = new StudentEntityDto();

        studentEntityDtoForCreate.setAccountEmail(accountDto.getEmail());
        studentEntityDtoForCreate.setLastname("IntegrityTest");
        studentEntityDtoForCreate.setFirstname("User");
        studentEntityDtoForCreate.setUsername("IntegrityUserTest");
        studentEntityDtoForCreate.setCardEntityName("Astarion, The Decadent_");
        studentEntityDtoForCreate.setGroupName("Teacher");

        String studentJson = mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(studentEntityDtoForCreate)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Assertions.assertNotNull(studentJson, "❌ POST /api/v1/students должен возвращать созданного студента");

        StudentEntityDto studentDtoWithId = objectMapper.createParser(studentJson).readValueAs(StudentEntityDto.class);

        UUID id = studentDtoWithId.getId();

        Assertions.assertNotNull(id, "❌ У созданного студента должен быть ID");

        studentEntityDto = studentDtoWithId;

        log.info("✅ Тест пройден (2/5)");
    }

    @Test
    @Order(3)
    @SneakyThrows
    void createLobbyTest(){
        log.info("🔄 Тест создания игрового лобби");

        String uuid = mockMvc.perform(
                        post("/api/v1/lobbies")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(asJsonString(
                                        Map.of("serverId", "192.168.1.100",
                                                "accountEmail",accountDto.getEmail())
                                ))
                )
                .andExpect(status().isCreated())
                .andExpect(content().string(Matchers.matchesPattern("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")))
                .andReturn().getResponse().getContentAsString().replace("\"", "");

        log.info(uuid);

        lobbyId = UUID.fromString(uuid);

        log.info("✅ Тест пройден (3/5)");
    }

    @Test
    @Order(4)
    @SneakyThrows
    void createMatchTest(){
        log.info("🔄 Тест создания матча по лобби");

        GameLobbyDto requestDto = new GameLobbyDto(
                lobbyId,
                InetAddress.getByName("192.168.1.100"),
                accountDto.getEmail()
        );

        log.info("requestDto {}", requestDto);

        String matchIdString = mockMvc.perform(post("/api/v1/matches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(requestDto)))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();

        assertDoesNotThrow(() -> {
            matchId = Integer.parseInt(matchIdString);
        });

        assertTrue(matchId != 0);

        log.info("✅ Тест пройден (4/5)");
    }

    @Test
    @Order(5)
    @SneakyThrows
    void end_endMatchTest(){
        log.info("🔄 Тест завершения матча");

        mockMvc.perform(put("/api/v1/matches/%s/end".formatted(matchId))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(studentEntityDto)))
                .andExpect(status().isOk());

        log.info("✅ Тест пройден (5/5)");
    }
}
