package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ServerSideException;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    public UserService userService;

    @Autowired
    public UserMapper userMapper;

    @Autowired
    public SessionController sessionController;

    @PostMapping("/register_teacher")
    public ResponseEntity<TeacherSimpleExhibitionDTO> registerTeacher(@RequestBody TeacherCreationDTO teacherCreationDTO) {
        String rawPassword = teacherCreationDTO.password();
        User user = userService.saveUser(userMapper.fromTeacherCreationDTO(teacherCreationDTO));
        if(user instanceof Teacher teacher) {
            TeacherSimpleExhibitionDTO teacherSimpleExhibitionDTO = userMapper.toTeacherSimpleExhibitionDTO(teacher);
            ResponseCookie cookie = sessionController.register(user, rawPassword);
            return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(teacherSimpleExhibitionDTO);
        }
        throw new ServerSideException("Couldn't accomplish the operation.");
    }


    @GetMapping("/find/{id}")
    public TeacherSimpleExhibitionDTO findTeacherById(@PathVariable("id") Long id) {
        User user = userService.findUserById(id);
        if(user instanceof Teacher teacher) {
            return userMapper.toTeacherSimpleExhibitionDTO(teacher);
        }
        throw new ResourceNotFoundException("Couldn't find user with the provided Id.");
    }
}
