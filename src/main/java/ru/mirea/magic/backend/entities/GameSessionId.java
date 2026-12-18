package ru.mirea.magic.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class GameSessionId implements Serializable {

    private static final long serialVersionUID = 8763783972661225870L;

    @Column(name = "lobby_id")
    private UUID lobbyId;

    @Column(name = "student_id")
    private UUID studentId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        GameSessionId entity = (GameSessionId) o;
        return Objects.equals(this.studentId, entity.studentId) &&
                Objects.equals(this.lobbyId, entity.lobbyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, lobbyId);
    }

}