package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListTasksUseCase {

    private final TaskRepository taskRepository;

    public List<Task> execute(Long projectId) {
        return taskRepository.findAllByProject(projectId);
    }
}