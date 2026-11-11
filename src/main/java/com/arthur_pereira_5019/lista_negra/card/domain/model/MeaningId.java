package com.arthur_pereira_5019.lista_negra.card.domain.model;

import jakarta.persistence.Entity;

import java.io.Serializable;

public class MeaningId implements Serializable {
    private String word;
    private int definition;

    public MeaningId(String word, int definition) {
        this.word = word;
        this.definition = definition;
    }
}
