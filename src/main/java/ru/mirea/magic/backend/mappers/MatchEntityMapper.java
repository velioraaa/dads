package ru.mirea.magic.backend.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.mirea.magic.backend.entities.MatchEntity;
import ru.mirea.magic.backend.models.MatchEntityDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface MatchEntityMapper {

    @Mapping(source = "lobby.account.email", target = "lobby.accountEmail")
    MatchEntityDto toMatchEntityDto(MatchEntity matchEntity);

    MatchEntity toEntity(MatchEntityDto matchEntityDto);
}