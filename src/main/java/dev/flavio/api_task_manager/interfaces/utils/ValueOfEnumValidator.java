package dev.flavio.api_task_manager.interfaces.utils;

import dev.flavio.api_task_manager.interfaces.rest.dto.ValueOfEnum;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;
import java.util.stream.Stream;

public class ValueOfEnumValidator implements ConstraintValidator<ValueOfEnum, Object> {
    private List<String> acceptedValues;

    @Override
    public void initialize(ValueOfEnum annotation) {
        acceptedValues = Stream.of(annotation.enumClass().getEnumConstants())
                .map(Enum::name)
                .toList();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // Deixa o @NotNull cuidar disso se for o caso
        }

        // Verifica se o valor enviado (String ou Enum) está na lista de aceitos
        return acceptedValues.contains(value.toString());
    }
}