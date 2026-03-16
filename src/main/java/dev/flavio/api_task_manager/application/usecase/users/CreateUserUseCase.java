package dev.flavio.api_task_manager.application.usecase.users;

import dev.flavio.api_task_manager.domain.model.Role;
import dev.flavio.api_task_manager.domain.model.User;
import dev.flavio.api_task_manager.domain.objectvalue.Email;
import dev.flavio.api_task_manager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository repository;

    public void execute(Input input) {
        repository.create(
                new User(
                        null,
                        input.name(),
                        new Email(input.email()),
                        input.password(),
                        Role.valueOf(input.role.name())
                )
        );
    }

    public record Input(String name, String email, String password, RoleUseCase role) {
    }

    public enum RoleUseCase {
        ADMIN,
        MEMBER;
    }
}
