package com.arthur_pereira_5019.lista_negra.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {
    @Test
    void testSmallPassword() {
        assertThrows(DomainException.class, () -> {
            new Password("Ab.1");
        });
    }

    @Test
    void testBigPassword() {
        String testPassword = "Ab.1";
        for(int i = 0; i < 34; i++) {
            testPassword += testPassword;
        }
        String finalTestPassword = testPassword;
        assertThrows(DomainException.class, () -> {
            new Password(finalTestPassword);
        });
    }

    @Test
    void testNullPassword() {
        assertThrows(DomainException.class, () -> {
            new Password(null);
        });
    }

    @Test
    void testNoUppercase() {
        assertThrows(DomainException.class, () -> {
            new Email("abcdefg.123");
        });
    }

    @Test
    void testNoLowercase() {
        assertThrows(DomainException.class, () -> {
            new Email("ABCDEFG.123");
        });
    }

    @Test
    void testNoSpecialCharacter() {
        assertThrows(DomainException.class, () -> {
            new Email("Abcdef1234");
        });
    }
    @Test
    void testNoDigits() {
        assertThrows(DomainException.class, () -> {
            new Email("Abcdef.....");
        });
    }
}