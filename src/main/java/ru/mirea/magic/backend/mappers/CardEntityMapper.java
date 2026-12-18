package ru.mirea.magic.backend.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.mirea.magic.backend.entities.CardEntity;
import ru.mirea.magic.backend.models.CardEntityDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CardEntityMapper {
    CardEntity toEntity(CardEntityDto cardEntityDto);

    CardEntityDto toCardEntityDto(CardEntity cardEntity);
}