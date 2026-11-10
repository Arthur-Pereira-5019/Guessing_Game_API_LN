package com.arthur_pereira_5019.lista_negra.user.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import jakarta.persistence.*;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Embedded
    private Name exhibitionName;

    @Embedded
    private Email email;

    @Embedded
    private Password password;

    abstract boolean isAccountVerified();

    public User(Email email, Name exhibitionName, Password password) {
        this.email = email;
        this.exhibitionName = exhibitionName;
        this.password = password;
    }

    protected User() {
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public Name getExhibitionName() {
        return exhibitionName;
    }

    public void setExhibitionName(Name exhibitionName) {
        this.exhibitionName = exhibitionName;
    }

    public String getId() {
        return id;
    }

    public String getPassword() {
        return password.getValue();
    }

    public void setPassword(Password password) {
        this.password = password;
    }

    public void verifyAccount() {
        return;
    }

    @Override
    public String getUsername() {
        return this.getEmail().getValue();
    }

}
