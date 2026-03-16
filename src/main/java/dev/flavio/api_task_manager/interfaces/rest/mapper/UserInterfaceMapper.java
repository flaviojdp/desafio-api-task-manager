package dev.flavio.api_task_manager.interfaces.rest.mapper;

import dev.flavio.api_task_manager.application.usecase.users.CreateUserUseCase;
import dev.flavio.api_task_manager.interfaces.rest.dto.UserCreateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserInterfaceMapper {
    CreateUserUseCase.Input toInput(UserCreateRequest request);
}
