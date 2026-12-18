package ru.mirea.magic.backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.net.InetAddress;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "game_lobby")
@AllArgsConstructor
@NoArgsConstructor
public class GameLobbyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "server_id", nullable = false)
    private InetAddress serverId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private AccountEntity account;

    @Override
    public String toString() {
        return "{\"GameLobbyEntity\":{"
                + "\"id\":" + id
                + ", \"serverId\":" + serverId
                + ", \"account\":" + account
                + "}}";
    }
}