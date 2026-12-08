package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.CardCategory;

import java.util.List;

public record BasicCardSimpleExhibitionDTO(String cardName, CardCategory cardCategory, int difficulty) {
}
