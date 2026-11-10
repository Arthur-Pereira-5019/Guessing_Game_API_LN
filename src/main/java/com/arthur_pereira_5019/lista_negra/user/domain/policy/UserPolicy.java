package com.arthur_pereira_5019.lista_negra.user.domain.policy;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UserPolicy {
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_PASSWORD_LENGTH = 128;
    public static final String UPPERCASE_REGEX = ".*[A-Z].*";
    public static final String LOWERCASE_REGEX = ".*[a-z].*";
    public static final String DIGIT_REGEX = ".*[0-9].*";
    public static final String SPECIAL_CHARACTER_REGEX = ".*[^a-zA-Z0-9].*";

    public static final Collection<? extends GrantedAuthority> TEACHER_AUTHORITIES = new ArrayList<>(List.of(
            new SimpleGrantedAuthority("ROLE_CREATE_MATCH")
    ));

    public static final Collection<? extends GrantedAuthority> VERIFIED_TEACHER_AUTHORITIES = new ArrayList<>(List.of(
            new SimpleGrantedAuthority("ROLE_CREATE_MATCH"),
            new SimpleGrantedAuthority("ROLE_SUGGEST")
    ));

    public static final Collection<? extends GrantedAuthority> ADMINISTRATOR_AUTHORITIES = new ArrayList<>(List.of(
            new SimpleGrantedAuthority("ROLE_ADMINISTRATOR"),
            new SimpleGrantedAuthority("ROLE_MODERATE"),
            new SimpleGrantedAuthority("ROLE_CREATE_CONTENT")
    ));

    public static final int MIN_EMAIL_LENGTH = 4;
    public static final int MAX_EMAIL_LENGTH = 256;
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
}
