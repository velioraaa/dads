package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.magic.backend.entities.CardEntity;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * DTO for {@link CardEntity}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardEntityDto {

    UUID id;
    String name;
    String manaCost;
    String cardType;
    String setTitle;
    String oracleText;
    Integer power;
    Integer toughness;
    List<Map<String, Object>> abilities;
    List<Map<String, Object>> equipment;
    List<Map<String, Object>> inventory;
}