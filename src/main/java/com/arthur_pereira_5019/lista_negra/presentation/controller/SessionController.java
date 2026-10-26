package com.arthur_pereira_5019.lista_negra.presentation.controller;

import com.arthur_pereira_5019.lista_negra.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.infrastructure.configuration.TokenService;
import com.arthur_pereira_5019.lista_negra.presentation.dto.session.LoginDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.mapper.UserMapper;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/session")
public class SessionController {
    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserMapper userMapper;

    //TODO: Find a safer way to exchange the raw password.
    protected ResponseCookie register(User user, String rawPassword) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(user, rawPassword);
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User) auth.getPrincipal());
        return tokenService.generateCookie(token);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(loginDTO.email(), loginDTO.password());
        var auth = authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User) auth.getPrincipal());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, tokenService.generateCookie(token).toString())
                .body("User logged in with success!");
    }
}
