package com.arthur_pereira_5019.lista_negra.application.service;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.domain.repository.UserRepository;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import org.apache.catalina.realm.UserDatabaseRealm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String login) {
        Email email = new Email(login);
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Couldn't find user with the provided E-Mail"));
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUserById(String id) {
        userRepository.delete(findUserById(id));
    }

    public User findUserById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Couldn't find user with the provided Id."));
    }

    public User verifyUserById(String id) {
        User user = findUserById(id);
        user.verifyAccount();
        return saveUser(user);
    }


}
