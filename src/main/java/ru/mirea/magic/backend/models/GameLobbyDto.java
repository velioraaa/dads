package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.magic.backend.entities.GameLobbyEntity;

import java.net.InetAddress;
import java.util.UUID;

/**
 * DTO for {@link GameLobbyEntity}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameLobbyDto {
    UUID id;
    InetAddress serverId;
    String accountEmail;
}