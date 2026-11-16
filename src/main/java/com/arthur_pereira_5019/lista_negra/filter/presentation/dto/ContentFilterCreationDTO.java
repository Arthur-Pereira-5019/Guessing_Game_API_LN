package com.arthur_pereira_5019.lista_negra.filter.presentation.dto;

import com.arthur_pereira_5019.lista_negra.filter.domain.enumerated.AdvisoryRating;

import java.util.List;

public record ContentFilterCreationDTO(AdvisoryRating advisoryRating, boolean afroReligiousTopics, boolean genderTopics, boolean genderSexualityTopics, List<Long> filterRegionsIDs) {
}
