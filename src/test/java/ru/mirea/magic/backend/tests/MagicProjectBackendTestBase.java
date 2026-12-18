package ru.mirea.magic.backend.tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.mirea.magic.backend.services.*;


@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.driver-class-name=org.postgresql.Driver",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.datasource.hikari.connection-timeout=1000",
        "spring.flyway.enabled=true",
        "spring.flyway.locations=classpath:db/migration",
        "logging.level.org.springframework.test.context=WARN",
        "logging.level.org.springframework.boot.test.context=WARN",
        "spring.output.ansi.enabled=always"
})
@Testcontainers
public abstract class MagicProjectBackendTestBase {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected AccountService accountService;

    @Autowired
    protected GameLobbyService gameLobbyService;

    @Autowired
    protected StudentService studentService;

    @Autowired
    protected CardService cardService;

    @Autowired
    protected ObjectMapper objectMapper;

    protected static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:17")
                    .withDatabaseName("magic-db-local-test")
                    .withUsername("magic-user")
                    .withPassword("test");


    static  {
        try {
            postgres.start();
            log.info("✅Postgres контейнер запущен.▶️");
            log.info("{}", postgres.getContainerInfo().getDriver());
            log.info("{}", postgres.getContainerInfo().getName());
        } catch (IllegalStateException e){
            log.error("⚠️Ошибка! По всей видимости Docker окружение не запущено.⏹️");
            throw new RuntimeException("⚠️Ошибка! По всей видимости Docker окружение не запущено.⏹️", e);
        }
    }

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    protected String asJsonString(Object obj) throws Exception {
        return new ObjectMapper().writeValueAsString(obj);
    }
}
