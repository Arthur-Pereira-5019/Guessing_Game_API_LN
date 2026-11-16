package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import org.springframework.data.util.Pair;

import java.util.List;

public record TipCreationDTO(String baseText, List<Pair<String, Integer>> associatedTerms) {
}
