package ru.mirea.magic.backend.mappers;

import org.mapstruct.*;
import ru.mirea.magic.backend.entities.StudentEntity;
import ru.mirea.magic.backend.models.StudentEntityDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentEntityMapper {
    @Mapping(source = "cardEntityName", target = "cardEntity.name")
    @Mapping(source = "groupName", target = "group.name")
    @Mapping(source = "accountEmail", target = "account.email")
    StudentEntity toEntity(StudentEntityDto studentEntityDto);

    @InheritInverseConfiguration(name = "toEntity")
    StudentEntityDto toStudentEntityDto(StudentEntity studentEntity);
}