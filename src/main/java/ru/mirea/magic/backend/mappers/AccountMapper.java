package ru.mirea.magic.backend.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import ru.mirea.magic.backend.entities.AccountEntity;
import ru.mirea.magic.backend.models.AccountDto;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface AccountMapper {
    AccountEntity toEntity(AccountDto accountDto);

    AccountDto toAccountDto(AccountEntity account);

    AccountEntity updateWithNull(AccountDto accountDto, @MappingTarget AccountEntity account);
}