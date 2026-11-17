package com.arthur_pereira_5019.lista_negra.card.service;

import com.arthur_pereira_5019.lista_negra.card.domain.model.Meaning;
import com.arthur_pereira_5019.lista_negra.card.domain.model.MeaningId;
import com.arthur_pereira_5019.lista_negra.card.infraestructure.MeaningRepository;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MeaningService {
    @Autowired
    private MeaningRepository meaningRepository;

    public Meaning createMeaning(Meaning meaning) {
        return meaningRepository.save(meaning);
    }

    public Meaning findMeaningById(MeaningId meaningId) {
        return meaningRepository.findById(meaningId).orElseThrow(() -> new ResourceNotFoundException("Couldn't find meaning with the provided id!"));
    }
}
