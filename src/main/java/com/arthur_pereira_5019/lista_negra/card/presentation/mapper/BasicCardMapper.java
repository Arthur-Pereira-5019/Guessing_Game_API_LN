package com.arthur_pereira_5019.lista_negra.card.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import com.arthur_pereira_5019.lista_negra.card.domain.model.Tip;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.*;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.presentation.BasicDataMapper;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.presentation.dto.ContentFilterCreationDTO;
import com.arthur_pereira_5019.lista_negra.filter.presentation.mapper.ContentFilterMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BasicCardMapper {
    @Autowired
    private ContentFilterMapper contentFilterMapper;

    @Autowired
    private BasicDataMapper basicDataMapper;

    @Autowired
    private TipMapper tipMapper;

    public BasicCard fromBasicCardCreation(BasicCardCreationDTO dto) {
        ContentFilter contentFilter = contentFilterMapper.fromContentFilterCreation(dto.getContentFilter());
        List<Name> names = basicDataMapper.fromListString(dto.getOtherNames());
        List<Tip> tips = new ArrayList<>();
        dto.getTipCreationDTOs().forEach(x -> tips.add(tipMapper.fromTipCreatioDTO(x)));
        return new BasicCard(contentFilter, dto.getCardCategory(), dto.getDifficulty(), new Name(dto.getName()), names, tips);
    }

    public BasicCardSimpleExhibitionDTO toSimpleExhibitionDTO(BasicCard basicCard) {
        String name = basicCard.getCardName().getValue();
        return new BasicCardSimpleExhibitionDTO(name, basicCard.getCardCategory(), basicCard.getDifficulty());
    }

    public BasicCardCompleteExhibitionDTO toCompleteExhibitionDTO(BasicCard basicCard) {
        String name = basicCard.getCardName().getValue();
        List<String> otherNames = basicCard.getOtherNames().stream().map(Name::getValue).toList();
        List<TipCompleteExhibitionDTO> tips = basicCard.getTips().stream().map(x -> tipMapper.toCompleteExhibitionDTO(x)).toList();

        return new BasicCardCompleteExhibitionDTO(name, otherNames, tips, basicCard.getCardCategory(), basicCard.getDifficulty());
    }
}
