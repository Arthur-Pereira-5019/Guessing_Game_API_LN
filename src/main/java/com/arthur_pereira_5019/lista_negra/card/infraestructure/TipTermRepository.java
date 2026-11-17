package com.arthur_pereira_5019.lista_negra.card.infraestructure;

import com.arthur_pereira_5019.lista_negra.card.domain.model.Tip;
import com.arthur_pereira_5019.lista_negra.card.domain.model.TipTerm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipTermRepository extends JpaRepository<TipTerm, Long> {
}
