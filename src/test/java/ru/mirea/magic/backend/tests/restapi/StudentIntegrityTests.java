package ru.mirea.magic.backend.tests.restapi;


import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.http.MediaType;
import ru.mirea.magic.backend.models.StudentEntityDto;
import ru.mirea.magic.backend.tests.MagicProjectBackendTestBase;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Order(7)
public class StudentIntegrityTests extends MagicProjectBackendTestBase {

    private static List<UUID> randomStudentUuids;

    private static List<String> randomStudentAccountEmails;


    @Test
    @SneakyThrows
    @Order(0)
    void createStudentTest(){
        log.info("🔄 Тест эндпоинта POST /api/v1/students");

        accountService.createAccount("user-test@mail.com", "hashed-password");

        StudentEntityDto studentEntityDto = new StudentEntityDto();
        studentEntityDto.setAccountEmail("user-test@mail.com");
        studentEntityDto.setUsername("username-test");
        studentEntityDto.setLastname("Test");
        studentEntityDto.setFirstname("User");
        studentEntityDto.setGroupName("Teacher");

        String studentJson = mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(studentEntityDto)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Assertions.assertNotNull(studentJson, "❌ POST /api/v1/students должен возвращать созданного студента");

        StudentEntityDto studentDtoWithId = objectMapper.createParser(studentJson).readValueAs(StudentEntityDto.class);

        UUID id = studentDtoWithId.getId();

        Assertions.assertNotNull(id, "❌ У созданного студента должен быть ID");

        log.info("✅ Создан студент {}", studentDtoWithId);

        log.info("✅ Проверка эндпоинта POST /api/v1/students пройдена");
    }

    @SneakyThrows
    @Test
    @Order(1)
    void getAllStudentsTest(){

        log.info("🔄 Тест эндпоинта GET /api/v1/students");

        String studentsJson = mockMvc.perform(get("/api/v1/students"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andReturn()
                .getResponse()
                .getContentAsString();

        List<Object> students = objectMapper.reader()
                .forType(StudentEntityDto.class)
                .readValues(studentsJson)
                .readAll();

        Assertions.assertFalse(students.isEmpty(), "❌Возвращаемый список студентов не должен быть пустой!");

        Random rnd = new Random();

        randomStudentUuids = students.stream()
                .map(o -> ((StudentEntityDto) o).getId())
                .collect(Collectors.toList());

        Collections.shuffle(randomStudentUuids, rnd);

        randomStudentUuids = randomStudentUuids.stream().limit(10).toList();

        randomStudentAccountEmails = students.stream()
                .map(o -> ((StudentEntityDto) o).getAccountEmail())
                .collect(Collectors.toList());

        Collections.shuffle(randomStudentAccountEmails, rnd);

        randomStudentAccountEmails = randomStudentAccountEmails.stream().limit(10).toList();

        log.info("✅ Проверка эндпоинта GET /api/v1/students пройдена");
    }

    @Test
    @SneakyThrows
    void findStudentsById(){
        log.info("🔄 Тест эндпоинта GET /api/v1/students/{id}");

        for (UUID studentUuid : randomStudentUuids) {
            log.info("Поиск по ID {}", studentUuid);

            String studentJson = mockMvc.perform(get("/api/v1/students/%s".formatted(studentUuid))
                            .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andReturn()
                    .getResponse()
                    .getContentAsString();

            StudentEntityDto studentEntityDto = objectMapper.createParser(studentJson).readValueAs(StudentEntityDto.class);

            Assertions.assertNotNull(studentEntityDto, "❌Студент по ID %s не найден".formatted(studentUuid));

            Assertions.assertEquals(studentUuid, studentEntityDto.getId(), "❌ID искомого студента и полученного не равны");

            log.info("✅Студент {} {} {} из {} найден",
                    studentEntityDto.getLastname(),
                    studentEntityDto.getUsername(),
                    studentEntityDto.getFirstname(),
                    studentEntityDto.getGroupName()
            );
        }

        log.info("✅ Проверка эндпоинта GET /api/v1/students/{id} пройдена");
    }

    @Test
    @SneakyThrows
    void findStudentsByEmail(){
        log.info("🔄 Тест эндпоинта GET /api/v1/students/by-account/{accountEmail}");

        for (String accountEmail : randomStudentAccountEmails) {
            log.info("Поиск по accountEmail {}", accountEmail);

            String studentJson = mockMvc.perform(get("/api/v1/students/by-account/%s".formatted(accountEmail))
                            .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andReturn()
                    .getResponse()
                    .getContentAsString();

            StudentEntityDto studentEntityDto = objectMapper.createParser(studentJson).readValueAs(StudentEntityDto.class);

            Assertions.assertNotNull(studentEntityDto, "❌Студент по email %s не найден".formatted(accountEmail));

            Assertions.assertEquals(accountEmail, studentEntityDto.getAccountEmail(), "❌Email искомого студента и полученного не равны");

            log.info("✅Студент по email {}: {} {} {} из {} найден",
                    accountEmail,
                    studentEntityDto.getLastname(),
                    studentEntityDto.getUsername(),
                    studentEntityDto.getFirstname(),
                    studentEntityDto.getGroupName()
            );
        }

        log.info("✅ Проверка эндпоинта GET /api/v1/students/by-account/{accountEmail} пройдена");
    }
}
