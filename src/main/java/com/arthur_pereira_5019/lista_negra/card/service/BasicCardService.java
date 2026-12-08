package com.arthur_pereira_5019.lista_negra.card.service;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import com.arthur_pereira_5019.lista_negra.card.infraestructure.BasicCardRepository;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

public class BasicCardService {
    @Autowired
    private BasicCardRepository basicCardRepository;

    public BasicCard createBasicCard(BasicCard basicCard) {
        return basicCardRepository.save(basicCard);
    }

    public BasicCard findCardById(Long id) {
        return basicCardRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Couldn't find the Card with the provided Id!"));
    }
}
