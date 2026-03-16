package dev.flavio.api_task_manager.infrastructure.persistence.mapper;

import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.objectvalue.Email;
import dev.flavio.api_task_manager.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {
    // Mapeamento de Domínio para Entidade (Persistência)
    @Mapping(target = "email", source = "email.value") // Extrai a String do Value Object
    @Mapping(target = "createdAt", ignore = true)
    // Deixa o @PrePersist da Entity cuidar disso
    UserEntity toEntity(User domain);

    // Mapeamento de Entidade para Domínio (Retorno do Banco)
    @Mapping(target = "email", source = "email", qualifiedByName = "stringToEmail")
    User toDomain(UserEntity entity);

    @Named("stringToEmail")
    default Email stringToEmail(String email) {
        return email != null ? new Email(email) : null;
    }
}
