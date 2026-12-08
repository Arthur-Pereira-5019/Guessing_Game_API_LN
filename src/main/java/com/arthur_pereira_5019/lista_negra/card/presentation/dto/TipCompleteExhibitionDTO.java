package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import java.util.List;

public record TipCompleteExhibitionDTO(String baseText, List<TipTermExhibitionDTO> associatedTerms) {
}
