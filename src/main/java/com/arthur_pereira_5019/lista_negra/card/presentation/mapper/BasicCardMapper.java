package com.arthur_pereira_5019.lista_negra.card.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.BasicCardCreationDTO;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.presentation.dto.ContentFilterCreationDTO;
import com.arthur_pereira_5019.lista_negra.filter.presentation.mapper.ContentFilterMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BasicCardMapper {
    @Autowired
    private ContentFilterMapper contentFilterMapper;

    public BasicCard fromBasicCardCreation(BasicCardCreationDTO dto) {
        ContentFilter contentFilter = contentFilterMapper.fromContentFilterCreation(dto.getContentFilter());
        return new BasicCard(contentFilter, dto.getCardCategory(), dto.getDifficulty(), new Name(dto.getName()));
    }
}
