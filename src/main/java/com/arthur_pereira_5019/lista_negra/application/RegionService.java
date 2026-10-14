package com.arthur_pereira_5019.lista_negra.application;

import com.arthur_pereira_5019.lista_negra.domain.model.Region;
import com.arthur_pereira_5019.lista_negra.domain.repository.RegionRepository;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import com.arthur_pereira_5019.lista_negra.presentation.dto.RegionCreationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegionService {
    @Autowired
    private RegionRepository regionRepository;

    public void saveRegion(Region region) {
        regionRepository.save(region);
    }

    public void appendSubRegion(Long id, Region b) {
        Region region = findRegionById(id);
        region.appendRegion(b);
        saveRegion(region);
    }

    public void removeSubRegion(Long id, Region b) {
        Region region = findRegionById(id);
        region.removeRegion(b);
        saveRegion(region);
    }

    public Region findRegionById(Long id) {
        return regionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Couldn't find region with the provided Id."));
    }

}
