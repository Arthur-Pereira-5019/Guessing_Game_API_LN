package com.arthur_pereira_5019.lista_negra.user.presentation.controller;

import com.arthur_pereira_5019.lista_negra.user.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Administrator;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.user.domain.model.User;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ResourceNotFoundException;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ServerSideException;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorCreationDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.mapper.UserMapper;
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
