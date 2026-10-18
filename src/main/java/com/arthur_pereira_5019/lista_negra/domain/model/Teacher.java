package com.arthur_pereira_5019.lista_negra.domain.model;

import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

public class Teacher extends User{
    private boolean verifiedAccount;

    @Override
    boolean isAccountVerified() {
        return verifiedAccount;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return this.getEmail().getValue();
    }

    public void verifyAccount() {
        verifiedAccount = true;
    }
}
