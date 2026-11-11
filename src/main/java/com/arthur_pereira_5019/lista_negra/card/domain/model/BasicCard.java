package com.arthur_pereira_5019.lista_negra.card.domain.model;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.CardCategory;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.common.domain.model.StudyMaterial;
import jakarta.persistence.OneToMany;

import java.util.List;

public class BasicCard extends GenericCardWithMaterial{
    private CardName cardName;
    private List<CardName> otherNames;
    @OneToMany
    private List<Tip> tips;
    private CardCategory cardCategory;
    private int difficulty;

    public BasicCard(ContentFilter contentFilter, StudyMaterial studyMaterial, CardCategory cardCategory, int difficulty, CardName cardName, List<CardName> otherNames, List<Tip> tips) {
        super(contentFilter, studyMaterial);
        this.cardCategory = cardCategory;
        this.difficulty = difficulty;
        this.cardName = cardName;
        this.otherNames = otherNames;
        this.tips = tips;
    }

    public boolean isHard() {
        return difficulty > 0;
    }

}
