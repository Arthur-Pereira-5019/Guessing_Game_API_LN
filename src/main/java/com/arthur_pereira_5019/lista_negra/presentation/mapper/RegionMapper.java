package com.arthur_pereira_5019.lista_negra.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.presentation.dto.RegionCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.RegionExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.domain.model.Region;
import org.springframework.stereotype.Service;

@Service
public class RegionMapper {
    public RegionCreationDTO regionCreation(Region region) {
        return new RegionCreationDTO(region.getName().getName(), region.getRegionLevel());
    }

    public RegionExhibitionDTO regionExhibition(Region region) {
        return new RegionExhibitionDTO(region.getName().getName(), region.getSubRegions(), region.getRegionLevel());
    }
}