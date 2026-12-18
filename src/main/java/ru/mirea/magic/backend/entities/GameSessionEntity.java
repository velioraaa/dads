package ru.mirea.magic.backend.entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "game_session")
@AllArgsConstructor
@NoArgsConstructor
public class GameSessionEntity {
    @EmbeddedId
    private GameSessionId id;
}