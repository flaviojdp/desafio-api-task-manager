package dev.flavio.api_task_manager.interfaces.rest.controllers;

import dev.flavio.api_task_manager.application.usecase.users.CreateUserUseCase;
import dev.flavio.api_task_manager.interfaces.rest.dto.UserCreateRequest;
import dev.flavio.api_task_manager.interfaces.rest.mapper.UserInterfaceMapper;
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
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final UserInterfaceMapper mapper;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid UserCreateRequest user){
        var domain = createUserUseCase.execute(mapper.toInput(user));
        return ResponseEntity.ok(domain.id());
    }
}
