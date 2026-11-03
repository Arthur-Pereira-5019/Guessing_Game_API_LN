package com.arthur_pereira_5019.lista_negra.application.service;

import com.arthur_pereira_5019.lista_negra.domain.model.Region;
import com.arthur_pereira_5019.lista_negra.domain.repository.RegionRepository;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.BadOperationException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class RegionService {
    @Autowired
    private RegionRepository regionRepository;

    public Region saveRegion(Region region) {
        return regionRepository.save(region);
    }

    public Region appendSubRegion(Long idA, Long idB) {
        Region regionA = findRegionById(idA);
        Region regionB = findRegionById(idB);
        regionA.appendRegion(regionB);
        return saveRegion(regionA);
    }

    public Region removeSubRegion(Long idA, Long idB) {
        Region regionA = findRegionById(idA);
        Region regionB = findRegionById(idB);
        if(regionA.removeRegion(regionB)) {
            return saveRegion(regionA);
        }
        throw new BadOperationException("Can't detach sub region as the regions aren't related!");
    }

    public void deleteRegion(Long id) {
        Region region = findRegionById(id);
        regionRepository.delete(region);
    }

    public Region findRegionById(Long id) {
        return regionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Couldn't find region with the provided Id."));
    }

}
