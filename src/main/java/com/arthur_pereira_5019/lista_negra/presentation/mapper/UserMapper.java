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

public class UserMapper {
    public User fromUserCreationDTO(UserCreationDTO userCreationDTO) {
        Email email = new Email(userCreationDTO.getEmail());
        Name name = new Name(userCreationDTO.getExhibitionName());
        Password password = new Password(userCreationDTO.getPassword());
        if(userCreationDTO instanceof TeacherCreationDTO teacherCreationDTO) {
            return new Teacher(email, name, password);
        }
        throw new RuntimeException("Cannot create Abstract User!");
    }

    public UserSimpleExhibitionDTO toUserSimpleExhibitionDTO(User user) {
        if(user instanceof Teacher teacher) {
            return new TeacherSimpleExhibitionDTO(user.getUsername(), user.getEmail().getValue(), user.getId());
        }
        throw new RuntimeException("Cannot create abstract User Simple Exhibition DTO!");
    }

}
