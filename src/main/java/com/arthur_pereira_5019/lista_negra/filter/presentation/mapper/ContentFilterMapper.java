package com.arthur_pereira_5019.lista_negra.filter.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.filter.application.service.RegionService;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.Region;
import com.arthur_pereira_5019.lista_negra.filter.presentation.dto.ContentFilterCreationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContentFilterMapper {
    @Autowired
    private RegionService regionService;

    public ContentFilter fromContentFilterCreation(ContentFilterCreationDTO dto) {
        return new ContentFilter(dto.advisoryRating(), dto.afroReligiousTopics(), obtainRegions(dto.filterRegionsIDs()), dto.genderSexualityTopics(), dto.genderTopics());
    }

    public List<Region> obtainRegions(List<Long> regionIDs) {
        ArrayList<Region> regions = new ArrayList<>();
        for (Long regionID : regionIDs) {
            regions.add(regionService.findRegionById(regionID));
        }
        return regions;
    }
}
