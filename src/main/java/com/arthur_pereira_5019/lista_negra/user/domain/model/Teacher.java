package com.arthur_pereira_5019.lista_negra.user.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import jakarta.persistence.Entity;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

import static com.arthur_pereira_5019.lista_negra.user.domain.policy.UserPolicy.VERIFIED_TEACHER_AUTHORITIES;

@Entity
public class Teacher extends User{
    private boolean verifiedAccount = false;

    @Override
    boolean isAccountVerified() {
        return verifiedAccount;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return VERIFIED_TEACHER_AUTHORITIES;
    }

    @Override
    public void verifyAccount() {
        verifiedAccount = true;
    }

    public Teacher(Email email, Name exhibitionName, Password password) {
        super(email, exhibitionName, password);
    }

    protected Teacher() {

    }
}
