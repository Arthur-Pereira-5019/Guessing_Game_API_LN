package com.arthur_pereira_5019.lista_negra.user.presentation.controller;

import com.arthur_pereira_5019.lista_negra.user.application.service.UserService;
import com.arthur_pereira_5019.lista_negra.user.domain.model.User;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.configuration.TokenService;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.LoginDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.mapper.UserMapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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
        return tokenService.generateResponseCookie(token);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response) {
        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(loginDTO.email(), loginDTO.password());
        Authentication auth = authenticationManager.authenticate(usernamePassword);
        String token = tokenService.generateToken((User) auth.getPrincipal());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, tokenService.generateResponseCookie(token).toString())
                .body("User logged in with success!");
    }
}
