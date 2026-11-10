package com.arthur_pereira_5019.lista_negra.card.domain.entity;

import com.arthur_pereira_5019.lista_negra.card.domain.enumerated.TipTermType;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.TipTermPolicy.MAX_TIP_TERM_EXTRA_PUNCTUATION;

public class TipTerm {
    private String term;
    private int meaning;
    private int associatedPunctuation;
    private TipTermType tipTermType;

    public TipTerm(int associatedPunctuation, int meaning, String term, TipTermType tipTermType) {
        this.associatedPunctuation = associatedPunctuation;
        this.meaning = meaning;
        this.term = term;
        this.tipTermType = tipTermType;
    }

    public int getAssociatedPunctuation() {
        return associatedPunctuation;
    }

    public void setAssociatedPunctuation(int associatedPunctuation) {
        if(associatedPunctuation <= 0) {
        }
        if(associatedPunctuation > MAX_TIP_TERM_EXTRA_PUNCTUATION) {

        }
        this.associatedPunctuation = associatedPunctuation;

    }

    public int getMeaning() {
        return meaning;
    }

    public void setMeaning(int meaning) {
        this.meaning = meaning;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public TipTermType getTipTermType() {
        return tipTermType;
    }

    public void setTipTermType(TipTermType tipTermType) {
        this.tipTermType = tipTermType;
    }
}
