package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy;
import jakarta.persistence.Entity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

import static com.arthur_pereira_5019.lista_negra.domain.policy.UserPolicy.VERIFIED_TEACHER_AUTHORITIES;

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
    public String getUsername() {
        return this.getEmail().getValue();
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
