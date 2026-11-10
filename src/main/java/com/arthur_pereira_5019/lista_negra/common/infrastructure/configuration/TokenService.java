package com.arthur_pereira_5019.lista_negra.common.infrastructure.configuration;

import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.TokenGenerationException;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.servlet.http.Cookie;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;


@Service
public class TokenService {
    //STRING FOR TEST PURPOSES.
    private String secret = "neQLrDaKHUf0TgsmGDELaUKSEP6RYc8k\npypbNTp01nxCRYtrwoyo4yLArszxd8oR";

    public String generateToken(UserDetails u) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create().withIssuer("MindCracker").withSubject(u.getUsername()).withExpiresAt(generateExpiry()).sign(algorithm);
        } catch (Exception e) {
            throw new TokenGenerationException("Error generating user Token");
        }
    }

    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm).withIssuer("MindCracker").build().verify(token).getSubject();
        } catch (JWTVerificationException e) {
            return "";
        }
    }

    private Instant generateExpiry() {
        return LocalDateTime.now().plusDays(14).toInstant(ZoneOffset.of("+0"));
    }

    public ResponseCookie generateResponseCookie(String token) {
        return ResponseCookie.from("jwt", token).httpOnly(true).secure(true).
                path("/").maxAge(50400).build();
    }

    public Cookie generateCookie(String token) {
        Cookie cookie = new Cookie("jwt",token);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(50400);
        return cookie;
    }
}
