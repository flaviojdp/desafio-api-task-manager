package dev.flavio.api_task_manager.application.usecase.tasks;

import dev.flavio.api_task_manager.domain.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteTaskUseCase {

    private final TaskRepository taskRepository;

    public void execute(Long id) {
        if (taskRepository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("Task not found");
        }
        taskRepository.delete(id);
    }
}