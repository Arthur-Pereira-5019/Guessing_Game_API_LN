package com.arthur_pereira_5019.lista_negra.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Name {
    @Column(name = "name")
    private String name;

    protected Name() {
    }

    public void validateName() {
        if(name == null || name.isEmpty()) {
            throw new DomainException("");
        }
    }

    public Name(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
