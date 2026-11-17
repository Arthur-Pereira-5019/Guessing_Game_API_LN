package com.arthur_pereira_5019.lista_negra.common.presentation;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BasicDataMapper {

    public List<Name> fromListString(List<String> stringList) {
        List<Name> names = new ArrayList<>();
        for (String string : stringList) {
            names.add(new Name(string));
        }
        return names;
    }
}
