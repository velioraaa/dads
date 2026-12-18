package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO for {@link ru.mirea.magic.backend.entities.MatchEntity}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatchEntityDto {
    Integer id;
    Instant startTime;
    Instant endTime;
    GameLobbyDto lobby;
    StudentEntityDto winner;

    @Override
    public String toString() {
        return "{\"MatchEntityDto\":{"
                + "\"id\":\"" + id + "\""
                + ", \"startTime\":" + startTime
                + ", \"endTime\":" + endTime
                + ", \"lobby\":" + lobby
                + ", \"winner\":" + winner
                + "}}";
    }
}