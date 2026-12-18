package ru.mirea.magic.backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "match")
@AllArgsConstructor
@NoArgsConstructor
public class MatchEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lobby_id")
    private GameLobbyEntity lobby;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_id")
    private StudentEntity winner;

    @Override
    public String toString() {
        return "{\"MatchEntity\":{"
                + "\"id\":\"" + id + "\""
                + ", \"startTime\":" + startTime
                + ", \"endTime\":" + endTime
                + ", \"lobby\":" + lobby
                + ", \"winner\":" + winner
                + "}}";
    }
}