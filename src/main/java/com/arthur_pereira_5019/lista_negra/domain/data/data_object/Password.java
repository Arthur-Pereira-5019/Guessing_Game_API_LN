package com.arthur_pereira_5019.lista_negra.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy.*;

@Embeddable
public class Password {
    @Column(length = MAX_PASSWORD_LENGTH)
    private String password;

    public Password(String password) {
        this.password = encrypt(validate(password));
    }

    public Password() {
    }

    public String getValue() {
        return password;
    }

    public void setValue(String password) {
        this.password = encrypt(validate(password));
    }

    private String validate(String password) {
        if(password == null || password.isBlank()) {
            throw new DomainException("Password cannot be empty or null!");
        }
        password = password.trim();
        int length = password.length();
        if(length < MIN_PASSWORD_LENGTH) {
            throw new DomainException("An password must have at least 8 characters!");
        }
        if(!password.matches(UPPERCASE_REGEX)) {
            throw new DomainException("Password must contain at least one uppercase character!");
        }
        if(!password.matches(LOWERCASE_REGEX)) {
            throw new DomainException("Password must contain at least one lowercase character!");
        }
        if(!password.matches(DIGIT_REGEX)) {
            throw new DomainException("Password must contain at least one number!");
        }
        if(!password.matches(SPECIAL_CHARACTER_REGEX)) {
            throw new DomainException("Password must contain at least one special character!");
        }
        return password;
    }

    public String encrypt(String rawPassword) {
        return new BCryptPasswordEncoder().encode(rawPassword);
    }

}
