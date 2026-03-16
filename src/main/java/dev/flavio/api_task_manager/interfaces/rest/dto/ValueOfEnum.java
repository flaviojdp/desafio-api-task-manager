package dev.flavio.api_task_manager.interfaces.rest.dto;

import dev.flavio.api_task_manager.interfaces.utils.ValueOfEnumValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValueOfEnumValidator.class)
public @interface ValueOfEnum {
    Class<? extends Enum<?>> enumClass();
    String message() default "Valor inválido para o campo";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}