package com.arthur_pereira_5019.lista_negra.application.service;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.domain.model.Administrator;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.domain.repository.UserRepository;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DomainException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.DuplicatedResourceException;
import com.arthur_pereira_5019.lista_negra.infrastructure.exception.ResourceNotFoundException;
import jakarta.annotation.PostConstruct;
import org.apache.catalina.realm.UserDatabaseRealm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class UserService implements UserDetailsService {
    @Value("${LN_ADMIN_EMAIL}")
    private String adminEmailString;

    @Value("${LN_ADMIN_PASSWORD}")
    private String adminPasswordString;

    @Value("${LN_ADMIN_NAME}")
    private String adminNameString;

    @Autowired
    private UserRepository userRepository;

    public UserDetails loadUserByUsername(String login) {
        Email email = new Email(login);
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Couldn't find user with the provided E-Mail"));
    }

    public User saveUser(User user) {
        try {
            return userRepository.save(user);
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicatedResourceException("User with the provided E-Mail already exists, check your spelling or try to login.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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

    @PostConstruct
    public void startupUsers() {
        Logger logger = Logger.getGlobal();
        try {
            Email email = new Email(adminEmailString);
            Name name = new Name(adminNameString);
            Password password = new Password(adminPasswordString);
            Administrator administrator = new Administrator(email, name, password);
            saveUser(administrator);
            logger.info("Created admin root user for the first time.");
        } catch (DuplicatedResourceException ignored) {
        } catch (Exception e) {
            logger.warning("Something is preventing the Root Admin of being created, check the Environment Variables or report this to your moderator.");
        }
    }


}
