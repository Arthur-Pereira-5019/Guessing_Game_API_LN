package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.RegionService;
import com.arthur_pereira_5019.lista_negra.domain.model.Region;
import com.arthur_pereira_5019.lista_negra.presentation.dto.region.RegionCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.region.SimplifiedRegionExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.RegionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static org.springframework.security.authorization.AuthorityReactiveAuthorizationManager.hasRole;

@RestController()
@RequestMapping("/api/region/")
public class RegionController {
    @Autowired
    private RegionService regionService;

    @Autowired
    private RegionMapper regionMapper;

    @PreAuthorize(value = "hasRole('CREATE_CONTENT')")
    @PostMapping("create")
    public SimplifiedRegionExhibitionDTO createRegion(@RequestBody RegionCreationDTO regionCreationDTO) {
        Region region = regionMapper.fromRegionCreation(regionCreationDTO);
        Region persistedRegion = regionService.saveRegion(region);
        return regionMapper.toSimplifiedRegionExhibition(persistedRegion);
    }

    @PreAuthorize(value = "hasRole('CREATE_CONTENT')")
    @GetMapping("find/{id}")
    public SimplifiedRegionExhibitionDTO findRegion(@PathVariable("id") Long id) {
        Region persistedRegion = regionService.findRegionById(id);
        return regionMapper.toSimplifiedRegionExhibition(persistedRegion);
    }

    @PreAuthorize(value = "hasRole('CREATE_CONTENT')")
    @DeleteMapping("delete")
    public SimplifiedRegionExhibitionDTO deleteRegion(@RequestBody RegionCreationDTO regionCreationDTO) {
        Region region = regionMapper.fromRegionCreation(regionCreationDTO);
        Region persistedRegion = regionService.saveRegion(region);
        return regionMapper.toSimplifiedRegionExhibition(persistedRegion);
    }

    @PreAuthorize(value = "hasRole('CREATE_CONTENT')")
    @PutMapping("append/{idA}/{idB}")
    public SimplifiedRegionExhibitionDTO appendRegion(@PathVariable("idA") Long idA, @PathVariable("idB") Long idB) {
        Region persistedRegion = regionService.appendSubRegion(idA, idB);
        return regionMapper.toSimplifiedRegionExhibition(persistedRegion);
    }

    @PreAuthorize(value = "hasRole('CREATE_CONTENT')")
    @PutMapping("detach/{idA}/{idB}")
    public SimplifiedRegionExhibitionDTO detachRegion(@PathVariable("idA") Long idA, @PathVariable("idB") Long idB) {
        Region persistedRegion = regionService.removeSubRegion(idA, idB);
        return regionMapper.toSimplifiedRegionExhibition(persistedRegion);
    }


}
