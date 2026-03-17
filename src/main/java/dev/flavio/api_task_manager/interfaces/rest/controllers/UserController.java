package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.users.CreateUserUseCase;
import dev.flavio.api_task_manager.interfaces.rest.dto.UserCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.mapper.UserInterfaceMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Operações relacionadas a usuários")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final UserInterfaceMapper mapper;

    @PostMapping
    @Operation(summary = "Cria um novo usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<?> create(@RequestBody @Valid UserCreateRequest user){
        var domain = createUserUseCase.execute(mapper.toInput(user));
        return ResponseEntity.ok(domain.id());
    }
}