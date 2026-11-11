package com.arthur_pereira_5019.lista_negra.card.domain.model;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.TipTermType;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.MeaningPolicy.WORD_MAXIMUM_LENGTH;
import static com.arthur_pereira_5019.lista_negra.card.domain.policy.TipTermPolicy.MAX_TIP_TERM_EXTRA_PUNCTUATION;

@Entity
public class TipTerm {
    @Id
    @GeneratedValue
    private Long id;

    @Column
    private Meaning meaning;

    @Column
    private int associatedPunctuation;

    @Column
    private TipTermType tipTermType;

    public TipTerm(int associatedPunctuation, Meaning meaning, TipTermType tipTermType) {
        setAssociatedPunctuation(associatedPunctuation);
        this.meaning = meaning;
        this.tipTermType = tipTermType;
    }

    public int getAssociatedPunctuation() {
        return associatedPunctuation;
    }

    public void setAssociatedPunctuation(int associatedPunctuation) {
        if(associatedPunctuation <= 0) {
            throw new DomainException("Punctuation should be at least one!");
        }
        if(associatedPunctuation > MAX_TIP_TERM_EXTRA_PUNCTUATION) {
            throw new DomainException("Punctuation should be at last "+MAX_TIP_TERM_EXTRA_PUNCTUATION+"!");
        }
        this.associatedPunctuation = associatedPunctuation;
    }

    public TipTermType getTipTermType() {
        return tipTermType;
    }

    public void setTipTermType(TipTermType tipTermType) {
        this.tipTermType = tipTermType;
    }

    public Long getId() {
        return id;
    }
}
