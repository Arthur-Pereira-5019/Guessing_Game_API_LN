package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.presentation.dto.RegionCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.RegionExhibitionDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegionController {
    @RequestMapping("")
    public RegionExhibitionDTO createRegion(RegionCreationDTO regionCreationDTO) {

    }
}
