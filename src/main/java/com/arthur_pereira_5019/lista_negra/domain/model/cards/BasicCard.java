package com.arthur_pereira_5019.lista_negra.domain.model.cards;

import com.arthur_pereira_5019.lista_negra.domain.data.enumerated.CardCategory;
import com.arthur_pereira_5019.lista_negra.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.domain.model.StudyMaterial;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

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
