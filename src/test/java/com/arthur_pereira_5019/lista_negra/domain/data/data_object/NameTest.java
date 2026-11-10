package com.arthur_pereira_5019.lista_negra.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameTest {
    @Test
    void testBigName() {
        assertThrows(DomainException.class, () -> {
            new Name("abcdefghijklmnopqrstuvwxyabcdefghijklmnopqrstuvwxyzzabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz");
        });
    }

    @Test
    void testSmallName() {
        assertThrows(DomainException.class, () -> {
            new Name("sma");
        });
        assertThrows(DomainException.class, () -> {
            new Name(null);
        });
    }

    @Test
    void testEmptyName() {
        assertThrows(DomainException.class, () -> {
            new Name("");
        });
    }

    @Test
    void testBlankName() {
        assertThrows(DomainException.class, () -> {
            new Name("         ");
        });
    }
    @Test
    void testNullName() {
        assertThrows(DomainException.class, () -> {
            new Name(null);
        });
    }
}