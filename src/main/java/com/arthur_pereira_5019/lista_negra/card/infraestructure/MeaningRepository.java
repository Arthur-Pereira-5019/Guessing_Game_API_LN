package com.arthur_pereira_5019.lista_negra.card.infraestructure;

import com.arthur_pereira_5019.lista_negra.card.domain.model.Meaning;
import com.arthur_pereira_5019.lista_negra.card.domain.model.MeaningId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeaningRepository extends JpaRepository<Meaning, MeaningId> {
}
