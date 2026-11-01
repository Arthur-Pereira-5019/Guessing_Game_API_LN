package com.arthur_pereira_5019.lista_negra.domain.repository;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByEmail(Email email);
}
