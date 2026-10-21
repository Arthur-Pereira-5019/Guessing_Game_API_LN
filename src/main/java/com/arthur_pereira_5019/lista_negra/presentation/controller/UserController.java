package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.repository.UserRepository;
import com.arthur_pereira_5019.lista_negra.presentation.dto.UserCreationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    public UserService userService;

    @PostMapping
    public UserSimpleExhibitionDTO createUser(UserCreationDTO userCreationDTO) {

    }
}
