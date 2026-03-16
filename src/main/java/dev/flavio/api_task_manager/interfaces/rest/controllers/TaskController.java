package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.tasks.*;
import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskResponse;
import dev.flavio.api_task_manager.interfaces.rest.dto.TaskUpdateRequest;
import dev.flavio.api_task_manager.interfaces.rest.mapper.TaskInterfaceMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final ListTasksUseCase listTasksUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;
    private final TaskInterfaceMapper mapper;

    @PostMapping
    public ResponseEntity<TaskResponse> create(@RequestBody @Valid TaskCreateRequest request, UriComponentsBuilder uriBuilder) {
        Task task = createTaskUseCase.execute(mapper.toInput(request));
        URI uri = uriBuilder.path("/api/task/{id}").buildAndExpand(task.id()).toUri();
        return ResponseEntity.created(uri).body(mapper.toResponse(task));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> get(@PathVariable Long id) {
        Task task = getTaskUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponse(task));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskResponse>> listByProject(@PathVariable Long projectId) {
        List<Task> tasks = listTasksUseCase.execute(projectId);
        List<TaskResponse> responses = tasks.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@PathVariable Long id, @RequestBody @Valid TaskUpdateRequest request) {
        Task task = updateTaskUseCase.execute(id, mapper.toInput(request));
        return ResponseEntity.ok(mapper.toResponse(task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteTaskUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}