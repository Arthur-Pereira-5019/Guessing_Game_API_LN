package com.arthur_pereira_5019.lista_negra.presentation.dto;

import com.arthur_pereira_5019.lista_negra.domain.model.data.enumerated.RegionLevel;
import com.arthur_pereira_5019.lista_negra.domain.model.Region;

import java.util.List;

public record RegionExhibitionDTO(String exhibitionDTO, List<Region> subRegions, RegionLevel regionLevel) {
}
