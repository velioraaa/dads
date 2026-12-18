package ru.mirea.magic.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatchEndDto {

    private int matchId;

    private StudentEntityDto winnerDto;

}
