package ru.mirea.magic.backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "card")
@AllArgsConstructor
@NoArgsConstructor
public class CardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "name", nullable = false, length = 256)
    private String name;

    @Column(name = "mana_cost", length = 256)
    private String manaCost;

    @Column(name = "card_type", length = 256)
    private String cardType;

    @Column(name = "set_title", length = 256)
    private String setTitle;

    @Column(name = "oracle_text", length = 256)
    private String oracleText;

    @Column(name = "power")
    private Integer power;

    @Column(name = "toughness")
    private Integer toughness;

    @Column(name = "abilities")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Map<String, Object>> abilities;

    @Column(name = "equipment")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Map<String, Object>> equipment;

    @Column(name = "inventory")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<Map<String, Object>> inventory;

}