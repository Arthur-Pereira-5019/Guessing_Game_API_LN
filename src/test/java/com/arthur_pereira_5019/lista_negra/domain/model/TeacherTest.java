package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Teacher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeacherTest {

    @Test
    void testCreation() {
        Email email = new Email("abcdef@gmail.com");
        Name name = new Name("Valid Citizen");
        Password password = new Password("Abclm.123");
        Teacher teacherTest = new Teacher(email, name, password);
        assertNotNull(teacherTest);
    }

}