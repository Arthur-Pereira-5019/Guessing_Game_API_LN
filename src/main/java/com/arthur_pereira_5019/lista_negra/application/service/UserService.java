package com.arthur_pereira_5019.lista_negra.application.service;

import com.arthur_pereira_5019.lista_negra.domain.repository.UserRepository;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import org.apache.catalina.realm.UserDatabaseRealm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String login) {
        return userRepository.findByEmail(login).orElseThrow(() -> new ResourceNotFoundException("Couldn't find user with the provided E-Mail"));
    }
}
