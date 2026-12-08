package com.arthur_pereira_5019.lista_negra.card.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.card.domain.data.data_object.TipText;
import com.arthur_pereira_5019.lista_negra.card.domain.model.Meaning;
import com.arthur_pereira_5019.lista_negra.card.domain.model.MeaningId;
import com.arthur_pereira_5019.lista_negra.card.domain.model.Tip;
import com.arthur_pereira_5019.lista_negra.card.domain.model.TipTerm;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.TipCompleteExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.TipCreationDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.TipTermCreationDTO;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.TipTermExhibitionDTO;
import com.arthur_pereira_5019.lista_negra.card.service.MeaningService;
import com.arthur_pereira_5019.lista_negra.card.service.TipTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TipMapper {
    @Autowired
    private MeaningService meaningService;

    @Autowired
    private TipTermMapper tipTermMapper;

    public Tip fromTipCreatioDTO(TipCreationDTO tipCreationDTO) {
        List<TipTerm> tipTermList = new ArrayList<>();
        for (TipTermCreationDTO associatedTerm : tipCreationDTO.associatedTerms()) {
            Meaning meaning = meaningService.findMeaningById(new MeaningId(associatedTerm.word(), associatedTerm.definition()));
            tipTermList.add(new TipTerm(associatedTerm.punctuation(), meaning, associatedTerm.tipTermType()));

        }
        return new Tip(tipTermList, new TipText(tipCreationDTO.baseText()));
    }

    public TipCompleteExhibitionDTO toCompleteExhibitionDTO(Tip tip) {
        List<TipTermExhibitionDTO> tipTerms = tip.getAssociatedTerms().stream().map(x -> tipTermMapper.toExhibition(x)).toList();
        return new TipCompleteExhibitionDTO(tip.getBaseText().getBaseText(), tipTerms);
    }
}
