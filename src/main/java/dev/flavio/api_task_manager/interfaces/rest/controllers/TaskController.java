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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Tasks", description = "Operações relacionadas a tarefas")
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
    @Operation(summary = "Cria uma nova tarefa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tarefa criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "422", description = "Erro de validação de regras de negócio (ex: WIP limit)")
    })
    public ResponseEntity<TaskResponse> create(@RequestBody @Valid TaskCreateRequest request, UriComponentsBuilder uriBuilder) {
        Task task = createTaskUseCase.execute(mapper.toInput(request));
        URI uri = uriBuilder.path("/api/task/{id}").buildAndExpand(task.id()).toUri();
        return ResponseEntity.created(uri).body(mapper.toResponse(task));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma tarefa pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefa encontrada"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> get(@PathVariable Long id) {
        Task task = getTaskUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponse(task));
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Lista tarefas de um projeto com filtros e ordenação")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso")
    })
    public ResponseEntity<List<TaskResponse>> listByProject(
            @PathVariable Long projectId,
            @Parameter(description = "Filtrar por status") @RequestParam(required = false) TaskStatus status,
            @Parameter(description = "Filtrar por prioridade") @RequestParam(required = false) TaskPriority priority,
            @Parameter(description = "Filtrar por responsável") @RequestParam(required = false) UUID assigneeId,
            @Parameter(description = "Filtrar por data de início") @RequestParam(required = false) LocalDateTime startDate,
            @Parameter(description = "Filtrar por data de fim") @RequestParam(required = false) LocalDateTime endDate,
            @Parameter(description = "Campo para ordenação") @RequestParam(required = false) String sortBy,
            @Parameter(description = "Direção da ordenação (ASC/DESC)") @RequestParam(required = false) String sortDirection
    ) {
        List<Task> tasks = listTasksUseCase.execute(projectId, status, priority, assigneeId, startDate, endDate, sortBy, sortDirection);
        List<TaskResponse> responses = tasks.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Busca textual de tarefas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso")
    })
    public ResponseEntity<List<TaskResponse>> search(@Parameter(description = "Texto para busca em título ou descrição") @RequestParam String text) {
        List<Task> tasks = searchTasksUseCase.execute(text);
        List<TaskResponse> responses = tasks.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/report/{projectId}")
    @Operation(summary = "Obtém relatório de tarefas do projeto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso")
    })
    public ResponseEntity<TaskReport> getReport(@PathVariable Long projectId) {
        TaskReport report = getTaskReportUseCase.execute(projectId);
        return ResponseEntity.ok(report);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma tarefa existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<TaskResponse> update(@PathVariable Long id, @RequestBody @Valid TaskUpdateRequest request) {
        Task task = updateTaskUseCase.execute(id, mapper.toInput(request));
        return ResponseEntity.ok(mapper.toResponse(task));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui uma tarefa")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Tarefa excluída com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteTaskUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}