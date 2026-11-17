package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.TipTermType;

public record TipTermCreationDTO(String word, Integer definition, TipTermType tipTermType, Integer punctuation) {
}
