package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.UserCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    public UserService userService;

    @Autowired
    public UserMapper userMapper;

    @PostMapping
    public UserSimpleExhibitionDTO createUser(@RequestBody UserCreationDTO userCreationDTO) {
        User user = userService.saveUser(userMapper.fromUserCreationDTO(userCreationDTO));
        return userMapper.toUserSimpleExhibitionDTO(user);
    }
}
