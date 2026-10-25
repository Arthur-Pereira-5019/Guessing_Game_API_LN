package com.arthur_pereira_5019.lista_negra.presentation.dto.user;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "userType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TeacherCreationDTO.class, name = "teacher"),
})
public abstract class UserCreationDTO {

    private final String email;
    private final String exhibitionName;
    private final String password;

    public UserCreationDTO(String email, String exhibitionName, String password) {
        this.email = email;
        this.exhibitionName = exhibitionName;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getExhibitionName() {
        return exhibitionName;
    }

    public String getPassword() {
        return password;
    }
}
