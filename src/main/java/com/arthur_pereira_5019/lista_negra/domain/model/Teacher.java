package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

import static com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy.VERIFIED_TEACHER_AUTHORITIES;

public class Teacher extends User{
    private boolean verifiedAccount;

    @Override
    boolean isAccountVerified() {
        return verifiedAccount;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return VERIFIED_TEACHER_AUTHORITIES;
    }

    @Override
    public String getUsername() {
        return this.getEmail().getValue();
    }

    @Override
    public void verifyAccount() {
        verifiedAccount = true;
    }
}
