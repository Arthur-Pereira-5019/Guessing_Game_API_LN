package com.arthur_pereira_5019.lista_negra.card.presentation.controller;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.BasicCardCompleteExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.BasicCardCreationDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.BasicCardSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.mapper.BasicCardMapper;
import com.arthur_pereira_5019.lista_negra.card.service.BasicCardService;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ResourceNotFoundException;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ServerSideException;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Administrator;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.user.domain.model.User;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorCreationDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.TeacherSimpleExhibitionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/basic_card")
public class BasicCardController {
    @Autowired
    private BasicCardService basicCardService;

    @Autowired
    private BasicCardMapper basicCardMapper;

    @PreAuthorize("hasRole('ROLE_CREATE_CONTENT')")
    @PostMapping("/create")
    public BasicCardSimpleExhibitionDTO createCard(@RequestBody BasicCardCreationDTO basicCardCreationDTO) {
        BasicCard basicCard = basicCardMapper.fromBasicCardCreation(basicCardCreationDTO);
        return basicCardMapper.toSimpleExhibitionDTO(basicCardService.createBasicCard(basicCard));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/find/{id}")
    public BasicCardCompleteExhibitionDTO findCardById(@PathVariable("id") Long id) {
        return basicCardMapper.toCompleteExhibitionDTO(basicCardService.findCardById(id));
    }
}
