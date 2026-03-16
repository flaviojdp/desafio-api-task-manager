package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetTaskUseCase {

    private final TaskRepository taskRepository;

    public Task execute(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
    }
}