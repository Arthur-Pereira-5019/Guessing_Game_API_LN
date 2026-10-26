package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.UserCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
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
        String rawPassword = teacherCreationDTO.getPassword();
        User user = userService.saveUser(userMapper.fromUserCreationDTO(teacherCreationDTO));
        UserSimpleExhibitionDTO userSimpleExhibitionDTO = userMapper.toUserSimpleExhibitionDTO(user);
        if(userSimpleExhibitionDTO instanceof TeacherSimpleExhibitionDTO teacherSimpleExhibitionDTO) {
            ResponseCookie cookie = sessionController.register(user, rawPassword);
            return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(teacherSimpleExhibitionDTO);
        }
        throw new RuntimeException("");
    }


    @GetMapping("/find/{id}")
    public UserSimpleExhibitionDTO findUserById(@PathVariable("id") Long id) {
        return userMapper.toUserSimpleExhibitionDTO(userService.findUserById(id));
    }
}
