package com.arthur_pereira_5019.lista_negra.card.domain.model;

import com.arthur_pereira_5019.lista_negra.card.domain.data.data_object.TipText;
import com.arthur_pereira_5019.lista_negra.common.domain.model.common.Readable;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.TipPolicy.TIP_MAXIMUM_LENGTH;

public class Tip implements Readable {
    @Id
    @GeneratedValue
    private Long id;

    @Embedded
    private TipText baseText;

    @OneToMany
    private List<TipTerm> associatedTerms = new ArrayList<>();

    public Tip(List<TipTerm> associatedTerms, TipText baseText) {
        this.baseText = baseText;
        setAssociatedTerms(associatedTerms);
    }

    protected Tip() {
    }

    public TipText getBaseText() {
        return baseText;
    }


    public void setAssociatedTerms(List<TipTerm> tipTerms) {
        for (TipTerm tipTerm : tipTerms) {
            if(!baseText.getBaseText().contains(tipTerm.getMeaning().getWord())) {
                throw new DomainException("Associated terms must be contained at the Tip text.");
            }
        }
        this.associatedTerms = tipTerms;
    }

    public int getReadingTime(int speedfactor) {
        String baseText = getBaseText().getBaseText();
        float time = 0;
        String[] splitted = baseText.split(" ");
        for (String string : splitted) {
            time += string.length()/10F;
        }
        return (int) Math.ceil(time*speedfactor);
    }

    public List<TipTerm> getAssociatedTerms() {
        return associatedTerms;
    }

    public Long getId() {
        return id;
    }
}
