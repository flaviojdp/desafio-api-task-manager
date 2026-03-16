package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.projects.*;
import dev.flavio.api_task_manager.domain.model.Project;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectResponse;
import dev.flavio.api_task_manager.interfaces.rest.dto.ProjectUpdateRequest;
import dev.flavio.api_task_manager.interfaces.rest.mapper.ProjectInterfaceMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/project")
@RequiredArgsConstructor
public class ProjectController {

    private final CreateProjectUseCase createProjectUseCase;
    private final GetProjectUseCase getProjectUseCase;
    private final ListProjectsUseCase listProjectsUseCase;
    private final UpdateProjectUseCase updateProjectUseCase;
    private final DeleteProjectUseCase deleteProjectUseCase;
    private final ProjectInterfaceMapper mapper;

    @PostMapping
    public ResponseEntity<ProjectResponse> create(@RequestBody @Valid ProjectCreateRequest request, UriComponentsBuilder uriBuilder) {
        Project project = createProjectUseCase.execute(mapper.toInput(request));
        URI uri = uriBuilder.path("/api/project/{id}").buildAndExpand(project.id()).toUri();
        return ResponseEntity.created(uri).body(mapper.toResponse(project));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> get(@PathVariable UUID id) {
        Project project = getProjectUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponse(project));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> list() {
        List<Project> projects = listProjectsUseCase.execute();
        List<ProjectResponse> responses = projects.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> update(@PathVariable UUID id, @RequestBody @Valid ProjectUpdateRequest request) {
        Project project = updateProjectUseCase.execute(id, mapper.toInput(request));
        return ResponseEntity.ok(mapper.toResponse(project));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteProjectUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}