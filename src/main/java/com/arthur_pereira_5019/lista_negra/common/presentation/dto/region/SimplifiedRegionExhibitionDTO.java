package com.arthur_pereira_5019.lista_negra.common.presentation.dto.region;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.RegionLevel;

import java.util.List;

public record SimplifiedRegionExhibitionDTO(Long id, String name, NoDepthRegionExhibitionDTO superRegion, List<NoDepthRegionExhibitionDTO> subRegions, RegionLevel regionLevel) {
}
