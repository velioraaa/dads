package ru.mirea.magic.backend.mappers;

import org.mapstruct.*;
import ru.mirea.magic.backend.entities.GameLobbyEntity;
import ru.mirea.magic.backend.models.GameLobbyDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface GameLobbyEntityMapper {
    @Mapping(source = "accountEmail", target = "account.email")
    GameLobbyEntity toEntity(GameLobbyDto gameLobbyDto);

    @Mapping(source = "account.email", target = "accountEmail")
    GameLobbyDto toGameLobbyEntityDto(GameLobbyEntity gameLobbyEntity);

    @InheritConfiguration(name = "toEntity")
    GameLobbyEntity updateWithNull(GameLobbyDto gameLobbyDto, @MappingTarget GameLobbyEntity gameLobbyEntity);
}