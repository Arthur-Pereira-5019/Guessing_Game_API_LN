package com.arthur_pereira_5019.lista_negra.user.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Email;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Password;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Administrator;
import com.arthur_pereira_5019.lista_negra.user.domain.model.Teacher;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorCreationDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.AdministratorSimpleExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.TeacherCreationDTO;
import com.arthur_pereira_5019.lista_negra.user.presentation.dto.TeacherSimpleExhibitionDTO;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {
    public Teacher fromTeacherCreationDTO(TeacherCreationDTO teacherCreationDTO) {
        Email email = new Email(teacherCreationDTO.email());
        Name name = new Name(teacherCreationDTO.exhibitionName());
        Password password = new Password(teacherCreationDTO.password());
        return new Teacher(email, name, password);
    }

    public Administrator fromAdministratorCreationDTO(AdministratorCreationDTO administratorCreationDTO) {
        Email email = new Email(administratorCreationDTO.email());
        Name name = new Name(administratorCreationDTO.exhibitionName());
        Password password = new Password(administratorCreationDTO.password());
        return new Administrator(email, name, password);
    }

    public TeacherSimpleExhibitionDTO toTeacherSimpleExhibitionDTO(Teacher user) {
        return new TeacherSimpleExhibitionDTO(user.getExhibitionName().getValue(), user.getEmail().getValue(), user.getId());
    }

    public AdministratorSimpleExhibitionDTO toAdministratorSimpleExhibitionDTO(Administrator user) {
        return new AdministratorSimpleExhibitionDTO(user.getExhibitionName().getValue(), user.getEmail().getValue(), user.getId());
    }

}
