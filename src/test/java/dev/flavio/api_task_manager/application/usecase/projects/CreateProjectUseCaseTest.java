package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateProjectUseCaseTest {

    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CreateProjectUseCase useCase;

    @Test
    void shouldCreateProjectSuccessfully() {
        var ownerId = UUID.randomUUID();
        var owner = new User(ownerId, "owner", null, null, null);
        var input = new CreateProjectUseCase.Input("Test Project", "Description", ownerId, Collections.emptyList());

        when(userRepository.findById(ownerId)).thenReturn(Optional.of(owner));
        when(userRepository.findAllById(Collections.emptyList())).thenReturn(Collections.emptyList());

        useCase.execute(input);

        verify(projectRepository).create(any(Project.class));
    }

    @Test
    void shouldThrowExceptionWhenOwnerNotFound() {
        var ownerId = UUID.randomUUID();
        var input = new CreateProjectUseCase.Input("Test Project", "Description", ownerId, Collections.emptyList());

        when(userRepository.findById(ownerId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
    }
}