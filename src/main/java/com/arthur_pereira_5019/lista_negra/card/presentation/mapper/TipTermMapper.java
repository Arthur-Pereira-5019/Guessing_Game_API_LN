package com.arthur_pereira_5019.lista_negra.card.presentation.mapper;

import com.arthur_pereira_5019.lista_negra.card.domain.model.Meaning;
import com.arthur_pereira_5019.lista_negra.card.domain.model.TipTerm;
import com.arthur_pereira_5019.lista_negra.card.presentation.dto.TipTermExhibitionDTO;
import org.springframework.stereotype.Service;

@Service
public class TipTermMapper {
    public TipTermExhibitionDTO toExhibition(TipTerm tipTerm) {
        Meaning meaning = tipTerm.getMeaning();
        String word = meaning.getWord();
        int definition = meaning.getDefinition();
        return new TipTermExhibitionDTO(tipTerm.getAssociatedPunctuation(), word, definition, tipTerm.getTipTermType());
    }
}
