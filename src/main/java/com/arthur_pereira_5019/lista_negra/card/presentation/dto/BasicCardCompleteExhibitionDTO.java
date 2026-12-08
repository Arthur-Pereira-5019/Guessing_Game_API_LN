package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.CardCategory;
import com.arthur_pereira_5019.lista_negra.card.domain.model.Tip;

import java.util.List;

public record BasicCardCompleteExhibitionDTO(String name, List<String> otherNames, List<TipCompleteExhibitionDTO> tips, CardCategory cardCategory, int difficulty) {
}
