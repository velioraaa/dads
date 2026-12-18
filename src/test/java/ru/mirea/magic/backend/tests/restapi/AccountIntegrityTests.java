package ru.mirea.magic.backend.tests.restapi;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.springframework.http.MediaType;
import ru.mirea.magic.backend.entities.AccountEntity;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.time.LocalDateTime;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Order(4)
class AccountIntegrityTests extends MagicProjectBackendTestBase {

    @SneakyThrows
    @Test
    void getAccountDtoFromEmail(){
        log.info("🔄Проверка эндпоинта GET /api/v1/accounts/{email}");

        mockMvc.perform(get("/api/v1/accounts/%s".formatted("kseoni4@gmail.com"))
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

        mockMvc.perform(get("/api/v1/accounts/%s".formatted("absd21345"))
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isBadRequest());

        log.info("✅ Тест эндпоинта GET /api/v1/accounts/{email} пройден");
    }

    @SneakyThrows
    @Test
    void createAccount(){
        log.info("🔄Проверка эндпоинта POST /api/v1/accounts");

        String contentAsString = mockMvc.perform(post("/api/v1/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(Map.of(
                                "email", "test-%s@example.com".formatted(LocalDateTime.now()),
                                "password", "hashed-password"
                        ))))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn().getResponse().getContentAsString();

        log.info("AccountDto: {}", contentAsString);

        log.info("✅ Проверка эндпоинта POST /api/v1/accounts пройден");
    }

    @Test
    void login_shouldReturnToken() throws Exception {
        log.info("🔄 Тест эндпоинта POST /api/v1/accounts/login");

        // 1. Предварительно сохраняем пользователя
        AccountEntity account = new AccountEntity();
        account.setEmail("user@example.com");
        account.setPassword("secret");

        accountService.createAccount("user@example.com", "secret");

        // 2. Отправляем HTTP‑запрос
        mockMvc.perform(post("/api/v1/accounts/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(Map.of(
                                "email", "user@example.com",
                                "password", "secret"
                        ))))
                .andExpect(status().isOk())
                .andExpect(content().string(Matchers.matchesPattern("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}")));

        log.info("✅ Проверка эндпоинта POST /api/v1/accounts/login пройден");
    }
}
