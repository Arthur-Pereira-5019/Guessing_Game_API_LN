package com.arthur_pereira_5019.lista_negra.domain.model.data.data_object;

import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import static com.arthur_pereira_5019.lista_negra.domain.policy.TextPolicy.MAX_NAME_LENGTH;
import static com.arthur_pereira_5019.lista_negra.domain.policy.TextPolicy.MIN_NAME_LENGTH;

@Embeddable
public class Name {
    @Column(name = "name", length = MAX_NAME_LENGTH)
    private String name;

    public Name(String name) {
        validateName(name);
        this.name = name;
    }

    protected Name() {
    }

    public void validateName(String name) {
        if(name == null || name.isEmpty()) {
            throw new DomainException("Name cannot be empty or null!");
        }
        if(name.length() < MIN_NAME_LENGTH) {
            throw new DomainException("Name must have at least "+MIN_NAME_LENGTH+" characters!");
        }
        if(name.length() > MAX_NAME_LENGTH) {
            throw new DomainException("Name must have at last "+MAX_NAME_LENGTH+" characters!");
        }
    }



    public String getName() {
        return name;
    }


    public void setName(String name) {
        validateName(name);
        this.name = name;
    }
}
