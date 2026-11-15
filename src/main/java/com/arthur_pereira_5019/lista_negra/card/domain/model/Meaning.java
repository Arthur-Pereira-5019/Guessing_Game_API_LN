package com.arthur_pereira_5019.lista_negra.card.domain.model;

import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.MeaningPolicy.MEANING_MAXIMUM_LENGTH;
import static com.arthur_pereira_5019.lista_negra.card.domain.policy.MeaningPolicy.WORD_MAXIMUM_LENGTH;

@Entity
@IdClass(MeaningId.class)
public class Meaning {
    @Id
    private String word;

    @Id
    private int definition;

    @Column
    private String text;

    public Meaning(String word, int definition, String text) {
        trimAndSetWord(word);
        validateDefinitionNumber(definition);
        trimAndSetText(text);
    }

    protected Meaning() {
    }

    public void validateDefinitionNumber(int definition) {
        if(definition <= 0) {
            throw new DomainException("Definition must be a positive value!");
        }
        this.definition = definition;
    }

    private void trimAndSetWord(String word) {
        if(word == null || word.isBlank()) {
            throw new DomainException("Word cannot be null or blank!");
        }
        word = word.trim();
        if(word.length() > WORD_MAXIMUM_LENGTH) {
            throw new DomainException("Word is way too long, should have at last "+WORD_MAXIMUM_LENGTH+" characters!");
        }
        this.word = word;
    }

    public void trimAndSetText(String text) {
        if(text == null || text.isBlank()) {
            throw new DomainException("Text cannot be null or blank!");
        }
        text = text.trim();
        if(text.length() > MEANING_MAXIMUM_LENGTH) {
            throw new DomainException("Text is way too long, should have at last "+MEANING_MAXIMUM_LENGTH+" characters!");
        }
        this.text = text;
    }



    public int getDefinition() {
        return definition;
    }

    public String getText() {
        return text;
    }

    public String getWord() {
        return word;
    }
}
