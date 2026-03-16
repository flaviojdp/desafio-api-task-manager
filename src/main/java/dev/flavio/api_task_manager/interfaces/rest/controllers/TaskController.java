package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.tasks.*;
import dev.flavio.api_task_manager.domain.model.Task;
import dev.flavio.api_task_manager.domain.model.TaskPriority;
import dev.flavio.api_task_manager.domain.model.TaskReport;
import dev.flavio.api_task_manager.domain.model.TaskStatus;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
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
    private final SearchTasksUseCase searchTasksUseCase;
    private final GetTaskReportUseCase getTaskReportUseCase;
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
    public ResponseEntity<List<TaskResponse>> listByProject(
            @PathVariable Long projectId,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority,
            @RequestParam(required = false) UUID assigneeId,
            @RequestParam(required = false) LocalDateTime startDate,
            @RequestParam(required = false) LocalDateTime endDate,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String sortDirection
    ) {
        List<Task> tasks = listTasksUseCase.execute(projectId, status, priority, assigneeId, startDate, endDate, sortBy, sortDirection);
        List<TaskResponse> responses = tasks.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<TaskResponse>> search(@RequestParam String text) {
        List<Task> tasks = searchTasksUseCase.execute(text);
        List<TaskResponse> responses = tasks.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/report/{projectId}")
    public ResponseEntity<TaskReport> getReport(@PathVariable Long projectId) {
        TaskReport report = getTaskReportUseCase.execute(projectId);
        return ResponseEntity.ok(report);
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