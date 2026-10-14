package com.arthur_pereira_5019.lista_negra.domain.repository;

import com.arthur_pereira_5019.lista_negra.domain.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<Region, Long> {
}
