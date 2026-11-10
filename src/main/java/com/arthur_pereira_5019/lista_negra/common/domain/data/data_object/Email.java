package com.arthur_pereira_5019.lista_negra.common.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.user.domain.policy.UserPolicy;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import static com.arthur_pereira_5019.lista_negra.user.domain.policy.UserPolicy.*;

@Embeddable
public class Email {
    @Column(length = UserPolicy.MAX_EMAIL_LENGTH, unique = true)
    private String email;

    public Email(String email) {
        this.email = validate(email);
    }

    protected Email() {
    }

    public String getValue() {
        return email;
    }

    public void setValue(String email) {
        this.email = validate(email);
    }

    private String validate(String email) {
        if(email == null || email.isBlank()) {
            throw new DomainException("E-Mail cannot be empty or null!");
        }
        email = email.trim();
        int length = email.length();
        if(length < MIN_EMAIL_LENGTH || length > MAX_EMAIL_LENGTH || !email.matches(EMAIL_REGEX)) {
            throw new DomainException("Please provide an valid E-Mail!");
        }
        return email;
    }
}
