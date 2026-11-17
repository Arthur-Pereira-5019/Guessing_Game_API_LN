package com.arthur_pereira_5019.lista_negra.card.service;

import com.arthur_pereira_5019.lista_negra.card.domain.model.Tip;
import com.arthur_pereira_5019.lista_negra.card.domain.model.TipTerm;
import com.arthur_pereira_5019.lista_negra.card.infraestructure.TipTermRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipTermService {
    @Autowired
    private TipTermRepository tipTermRepository;

    public TipTerm createTipTerm(TipTerm tipTerm) {
        return tipTermRepository.save(tipTerm);
    }
}
