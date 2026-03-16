package dev.flavio.api_task_manager.domain.objectvalue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    @Test
    void shouldCreateEmailWhenValid() {
        Email email = new Email("user@email.com");

        assertEquals("user@email.com", email.value());
    }

    @Test
    void shouldThrowExceptionWhenEmailInvalid() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Email("invalid-email")
        );
    }

    @Test
    void shouldThrowExceptionWhenEmailNull() {
        assertThrows(
                NullPointerException.class,
                () -> new Email(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenEmailBlank() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Email("")
        );
    }

}