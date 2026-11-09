package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.model.user.Administrator;
import com.arthur_pereira_5019.lista_negra.domain.model.user.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.user.User;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ServerSideException;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.AdministratorCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.AdministratorSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    public UserService userService;

    @Autowired
    public UserMapper userMapper;

    @Autowired
    public SessionController sessionController;

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping("/register_administrator")
    public ResponseEntity<AdministratorSimpleExhibitionDTO> registerAdministrator(@RequestBody AdministratorCreationDTO administratorCreationDTO) {
        String rawPassword = administratorCreationDTO.password();
        User user = userService.saveUser(userMapper.fromAdministratorCreationDTO(administratorCreationDTO));
        if(user instanceof Administrator administrator) {
            AdministratorSimpleExhibitionDTO administratorSimpleExhibitionDTO = userMapper.toAdministratorSimpleExhibitionDTO(administrator);
            ResponseCookie cookie = sessionController.register(user, rawPassword);
            return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(administratorSimpleExhibitionDTO);
        }
        throw new ServerSideException("Couldn't accomplish the operation.");
    }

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

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/find_teacher/{id}")
    public TeacherSimpleExhibitionDTO findTeacherById(@PathVariable("id") String id) {
        User user = userService.findUserById(id);
        if(user instanceof Teacher teacher) {
            return userMapper.toTeacherSimpleExhibitionDTO(teacher);
        }
        throw new ResourceNotFoundException("Couldn't find user with the provided Id.");
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/find_admin/{id}")
    public AdministratorSimpleExhibitionDTO findAdminById(@PathVariable("id") String id) {
        User user = userService.findUserById(id);
        if(user instanceof Administrator administrator) {
            System.out.println(new ArrayList<>(user.getAuthorities()).getFirst());
            return userMapper.toAdministratorSimpleExhibitionDTO(administrator);
        }
        throw new ResourceNotFoundException("Couldn't find user with the provided Id.");
    }
}
