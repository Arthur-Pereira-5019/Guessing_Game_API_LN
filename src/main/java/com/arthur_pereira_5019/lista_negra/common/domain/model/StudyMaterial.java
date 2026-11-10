package com.arthur_pereira_5019.lista_negra.common.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class StudyMaterial {
    @Id
    @GeneratedValue
    private Long id;

    protected StudyMaterial() {
    }
}
