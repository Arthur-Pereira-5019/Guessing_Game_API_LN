package com.arthur_pereira_5019.lista_negra.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {
    @Test
    void testInvalidEmail() {
        assertThrows(DomainException.class, () -> {
            new Email("abcdefgmail.com");
        });
        assertThrows(DomainException.class, () -> {
            new Email("");
        });
        assertThrows(DomainException.class, () -> {
            new Email(null);
        });
    }
}