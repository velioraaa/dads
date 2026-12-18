package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.magic.backend.entities.StudentEntity;

import java.util.UUID;

/**
 * DTO for {@link StudentEntity}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntityDto {
    UUID id;
    String accountEmail;
    String username;
    String firstname;
    String lastname;
    String groupName;
    String cardEntityName;
}