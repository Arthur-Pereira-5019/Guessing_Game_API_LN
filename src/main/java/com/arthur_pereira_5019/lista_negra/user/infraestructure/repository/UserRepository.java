package com.arthur_pereira_5019.lista_negra.user.infraestructure.repository;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.user.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(Email email);
}
