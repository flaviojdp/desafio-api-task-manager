package dev.flavio.api_task_manager.application.usecase.projects;

import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.domain.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListProjectsUseCaseTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ListProjectsUseCase useCase;

    @Test
    void shouldReturnListOfProjects() {
        var project1 = new Project(1L, "Project 1", "Desc 1", null, Collections.emptyList());
        var project2 = new Project(2L, "Project 2", "Desc 2", null, Collections.emptyList());
        var projects = List.of(project1, project2);

        when(projectRepository.findAll()).thenReturn(projects);

        var result = useCase.execute();

        assertEquals(2, result.size());
        assertEquals(projects, result);
    }

    @Test
    void shouldReturnEmptyListWhenNoProjectsFound() {
        when(projectRepository.findAll()).thenReturn(Collections.emptyList());

        var result = useCase.execute();

        assertEquals(0, result.size());
        assertEquals(Collections.emptyList(), result);
    }
}