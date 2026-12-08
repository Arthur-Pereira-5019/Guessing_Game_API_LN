package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.TipTermType;

public record TipTermExhibitionDTO(int punctuation, String word, int definition, TipTermType tipTermType) {
}
