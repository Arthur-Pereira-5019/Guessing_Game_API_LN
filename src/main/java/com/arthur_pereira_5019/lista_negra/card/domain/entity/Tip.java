package com.arthur_pereira_5019.lista_negra.card.domain.entity;

import com.arthur_pereira_5019.lista_negra.common.domain.model.common.Readable;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.List;

public class Tip implements Readable {
    @Id
    @GeneratedValue
    private Long id;
    private String baseText;
    private List<TipTerm> associatedTerms;

    public Tip(List<TipTerm> associatedTerms, String baseText, Long id) {
        this.associatedTerms = associatedTerms;
        this.baseText = baseText;
        this.id = id;
    }

    public String getBaseText() {
        return baseText;
    }

    public void setBaseText(String baseText) {
        this.baseText = baseText;
    }

    public int getReadingTime(int speedfactor) {
        float time = 0;
        String[] splitted = baseText.split(" ");
        for (String string : splitted) {
            time += string.length()/10F;
        }
        return (int) Math.ceil(time*speedfactor);
    }
}
