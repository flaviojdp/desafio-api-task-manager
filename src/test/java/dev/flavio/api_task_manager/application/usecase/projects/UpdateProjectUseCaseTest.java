package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateProjectUseCaseTest {

    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UpdateProjectUseCase useCase;

    @Test
    void shouldUpdateProjectSuccessfully() {
        var projectId = 1L;
        var existingProject = new Project(projectId, "Old Name", "Old Desc", null, Collections.emptyList());
        var input = new UpdateProjectUseCase.Input("New Name", "New Desc", null, null);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(existingProject));

        useCase.execute(projectId, input);

        verify(projectRepository).update(any(Project.class));
    }
}