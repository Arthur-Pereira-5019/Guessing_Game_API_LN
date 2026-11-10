package com.arthur_pereira_5019.lista_negra.user.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.user.domain.policy.UserPolicy;
import jakarta.persistence.Entity;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Entity
public class Administrator extends User{
    @Override
    boolean isAccountVerified() {
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return UserPolicy.ADMINISTRATOR_AUTHORITIES;
    }

    protected Administrator() {
    }

    public Administrator(Email email, Name exhibitionName, Password password) {
        super(email, exhibitionName, password);
    }
}
