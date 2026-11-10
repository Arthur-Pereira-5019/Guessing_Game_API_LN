package com.arthur_pereira_5019.lista_negra.filter.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.presentation.dto.region.NoDepthRegionExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.common.presentation.dto.region.RegionCreationDTO;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.Region;
import com.arthur_pereira_5019.lista_negra.common.presentation.dto.region.SimplifiedRegionExhibitionDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegionMapper {
    public RegionCreationDTO toRegionCreation(Region region) {
        return new RegionCreationDTO(region.getName().getValue(), region.getRegionLevel());
    }

    public SimplifiedRegionExhibitionDTO toSimplifiedRegionExhibition(Region region) {
        if(region == null) {
            return null;
        }
        return new SimplifiedRegionExhibitionDTO(region.getId(), region.getName().getValue(), toNoDepthRegionExhibition(region.getSuperRegion()), toNoDepthRegionExhibitionList(region.getSubRegions()), region.getRegionLevel());
    }

    public List<NoDepthRegionExhibitionDTO> toNoDepthRegionExhibitionList(List<Region> regions) {
        return regions.stream().map(this::toNoDepthRegionExhibition).toList();
    }

    public NoDepthRegionExhibitionDTO toNoDepthRegionExhibition(Region region) {
        if(region == null) {
            return null;
        }
        return new NoDepthRegionExhibitionDTO(region.getId(), region.getName().getValue(), region.getRegionLevel());
    }

    public Region fromRegionCreation(RegionCreationDTO region) {
        return new Region(new Name(region.name()), region.regionLevel(), new ArrayList<>());
    }
}