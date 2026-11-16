package com.arthur_pereira_5019.lista_negra.card.service;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import com.arthur_pereira_5019.lista_negra.card.infraestructure.BasicCardRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class BasicCardService {
    @Autowired
    private BasicCardRepository basicCardRepository;

    public void createBasicCard(BasicCard basicCard) {
        basicCardRepository.save(basicCard);
    }
}
