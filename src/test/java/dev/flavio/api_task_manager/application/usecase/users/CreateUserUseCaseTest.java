package dev.flavio.api_task_manager.application.usecase.users;

import dev.flavio.api_task_manager.domain.model.Role;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.objectvalue.Email;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

        var user = new User(UUID.randomUUID(), "nome", new Email("test@email.com"), "123456", Role.ADMIN);
        when(repository.create(any(User.class))).thenReturn(user);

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
        
        var user = new User(UUID.randomUUID(), "nome", new Email("test@email.com"), "123456", Role.ADMIN);
        when(repository.create(any(User.class))).thenReturn(user);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        useCase.execute(input);

        verify(repository).create(captor.capture());

        User capturedUser = captor.getValue();

        assertEquals("test@email.com", capturedUser.email().value());
        assertEquals(Role.ADMIN, capturedUser.role());
    }
}