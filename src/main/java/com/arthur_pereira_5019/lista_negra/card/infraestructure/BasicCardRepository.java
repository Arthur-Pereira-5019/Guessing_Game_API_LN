package com.arthur_pereira_5019.lista_negra.card.infraestructure;

import com.arthur_pereira_5019.lista_negra.card.domain.model.BasicCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BasicCardRepository extends JpaRepository<BasicCard, Long> {
}
