package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.projects.*;
import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectResponse;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectUpdateRequest;
import dev.flavio.api_task_manager.interfaces.rest.mapper.ProjectInterfaceMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/project")
@RequiredArgsConstructor
@Tag(name = "Projects", description = "Operações relacionadas a projetos")
public class ProjectController {

    private final CreateProjectUseCase createProjectUseCase;
    private final GetProjectUseCase getProjectUseCase;
    private final ListProjectsUseCase listProjectsUseCase;
    private final UpdateProjectUseCase updateProjectUseCase;
    private final DeleteProjectUseCase deleteProjectUseCase;
    private final ProjectInterfaceMapper mapper;

    @PostMapping
    @Operation(summary = "Cria um novo projeto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Projeto criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos")
    })
    public ResponseEntity<ProjectResponse> create(@RequestBody @Valid ProjectCreateRequest request, UriComponentsBuilder uriBuilder) {
        Project project = createProjectUseCase.execute(mapper.toInput(request));
        URI uri = uriBuilder.path("/api/project/{id}").buildAndExpand(project.id()).toUri();
        return ResponseEntity.created(uri).body(mapper.toResponse(project));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um projeto pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Projeto encontrado"),
            @ApiResponse(responseCode = "404", description = "Projeto não encontrado")
    })
    public ResponseEntity<ProjectResponse> get(@PathVariable Long id) {
        Project project = getProjectUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponse(project));
    }

    @GetMapping
    @Operation(summary = "Lista todos os projetos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de projetos retornada com sucesso")
    })
    public ResponseEntity<List<ProjectResponse>> list() {
        List<Project> projects = listProjectsUseCase.execute();
        List<ProjectResponse> responses = projects.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um projeto existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Projeto atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Projeto não encontrado")
    })
    public ResponseEntity<ProjectResponse> update(@PathVariable Long id, @RequestBody @Valid ProjectUpdateRequest request) {
        Project project = updateProjectUseCase.execute(id, mapper.toInput(request));
        return ResponseEntity.ok(mapper.toResponse(project));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um projeto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Projeto excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Projeto não encontrado")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteProjectUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}