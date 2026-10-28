package com.arthur_pereira_5019.lista_negra.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.domain.model.User;
import com.arthur_pereira_5019.lista_negra.presentation.controller.UserSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.TeacherSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.presentation.dto.user.UserCreationDTO;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {
    public Teacher fromTeacherCreationDTO(TeacherCreationDTO teacherCreationDTO) {
        Email email = new Email(teacherCreationDTO.email());
        Name name = new Name(teacherCreationDTO.exhibitionName());
        Password password = new Password(teacherCreationDTO.password());
        return new Teacher(email, name, password);
    }

    public TeacherSimpleExhibitionDTO toTeacherSimpleExhibitionDTO(Teacher user) {
        return new TeacherSimpleExhibitionDTO(user.getUsername(), user.getEmail().getValue(), user.getId());
    }

}
