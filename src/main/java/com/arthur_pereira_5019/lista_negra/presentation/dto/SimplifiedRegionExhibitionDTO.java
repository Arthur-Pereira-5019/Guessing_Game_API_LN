package com.arthur_pereira_5019.lista_negra.presentation.dto;

import com.arthur_pereira_5019.lista_negra.domain.model.data.enumerated.RegionLevel;

import java.util.List;

public record SimplifiedRegionExhibitionDTO(Long id, String name, NoDepthRegionExhibitionDTO superRegion, List<NoDepthRegionExhibitionDTO> subRegions, RegionLevel regionLevel) {
}
