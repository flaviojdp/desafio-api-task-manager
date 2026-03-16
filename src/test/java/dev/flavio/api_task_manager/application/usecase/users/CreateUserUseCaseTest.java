package dev.flavio.api_task_manager.application.usecase.users;

import dev.flavio.api_task_manager.domain.model.Role;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private CreateUserUseCase useCase;

    @Test
    void shouldCreateUserSuccessfully() {

        var input = new CreateUserUseCase.Input(
                "nome",
                "test@email.com",
                "123456",
                CreateUserUseCase.RoleUseCase.ADMIN
        );

        useCase.execute(input);

        verify(repository).create(any(User.class));
    }

    @Test
    void shouldCreateUserWithCorrectData() {

        var input = new CreateUserUseCase.Input(
                "nome",
                "test@email.com",
                "123456",
                CreateUserUseCase.RoleUseCase.ADMIN
        );

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        useCase.execute(input);

        verify(repository).create(captor.capture());

        User user = captor.getValue();

        assertEquals("test@email.com", user.email().value());
        assertEquals(Role.ADMIN, user.role());
    }
}