package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetProjectUseCaseTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private GetProjectUseCase useCase;

    @Test
    void shouldReturnProjectWhenFound() {
        var projectId = 1L;
        var project = new Project(projectId, "Test", "Desc", null, null);

        when(projectRepository.findById(projectId)).thenReturn(Optional.of(project));

        var result = useCase.execute(projectId);

        assertEquals(project, result);
    }

    @Test
    void shouldThrowExceptionWhenProjectNotFound() {
        var projectId = 1L;

        when(projectRepository.findById(projectId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(projectId));
    }
}