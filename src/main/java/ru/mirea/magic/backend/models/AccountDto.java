package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.magic.backend.entities.AccountEntity;

import java.util.UUID;

/**
 * DTO for {@link AccountEntity}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {
    UUID id;
    String email;
}