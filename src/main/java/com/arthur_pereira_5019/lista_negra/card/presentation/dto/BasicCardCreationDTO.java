package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.CardCategory;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.presentation.dto.ContentFilterCreationDTO;

import java.util.List;

public class BasicCardCreationDTO extends CardCreationDTO{
    private String name;
    private List<String> otherNames;
    private List<TipCreationDTO> tipCreationDTOs;
    private CardCategory cardCategory;
    private int difficulty;

    public BasicCardCreationDTO(ContentFilterCreationDTO contentFilter) {
        super(contentFilter);
    }

    public CardCategory getCardCategory() {
        return cardCategory;
    }

    public void setCardCategory(CardCategory cardCategory) {
        this.cardCategory = cardCategory;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getOtherNames() {
        return otherNames;
    }

    public void setOtherNames(List<String> otherNames) {
        this.otherNames = otherNames;
    }

    public List<TipCreationDTO> getTipCreationDTOs() {
        return tipCreationDTOs;
    }

    public void setTipCreationDTOs(List<TipCreationDTO> tipCreationDTOs) {
        this.tipCreationDTOs = tipCreationDTOs;
    }
}
