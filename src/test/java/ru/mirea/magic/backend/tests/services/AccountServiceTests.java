package ru.mirea.magic.backend.tests.services;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import ru.mirea.magic.backend.models.AccountDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@Order(1)
class AccountServiceTests extends MagicProjectBackendTestBase {

    private static final String EXISTING_EMAIL = "kseoni4@gmail.com";

    @Test
    void findExistingAccountByEmail(){
        log.info("🔄Тест поиска существующего аккаунта по email");

        AccountDto accountByEmail = accountService.findAccountByEmail(EXISTING_EMAIL);

        assertInstanceOf(AccountDto.class, accountByEmail,"❌findAccountByEmail должен возвращать AccountDto!");

        assertEquals(EXISTING_EMAIL, accountByEmail.getEmail(), "❌Искомый email и найденный аккаунт не совпадают");

        log.info("✅Тест поиска аккаунта по email пройден");
    }

    @Test
    void createAndFindSameTestAccount() {

        log.info("🔄Тест создания и получения аккаунта");

        AccountDto created = accountService.createAccount(
                "test@example.com",
                "password123"
        );

        AccountDto result = accountService.findAccountByEmail("test@example.com");

        assertNotNull(result, "❌Аккаунт не найден");
        assertEquals("test@example.com",result.getEmail(), "❌Поле email не совпадает с созданным");
        assertEquals(created.getId(), result.getId(), "❌ UUID объектов не совпадают");

        log.info("✅Тест создания и получения аккаунта пройден");
    }

    @Test
    void findAccountByEmail_shouldReturnNull_whenEmailNotFound() {
        log.info("🔄Тест поиска несуществующего аккаунта");

        AccountDto result = accountService.findAccountByEmail("unknown@example.com");
        assertNull(result, "❌ Должен вернуть null, если такого аккаунта нет");

        log.info("✅Тест пройден");
    }

}
