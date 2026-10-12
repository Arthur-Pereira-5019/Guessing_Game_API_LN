package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.domain.data.enumerated.RegionLevel;
import jakarta.persistence.Entity;

import java.util.List;

/**
 * Used to characterize expected local knowledge on a Filter.
 */
@Entity
public class Region {
    private Name name;

    /**
     * List regions that are contained by this bigger region, useful to suggest other regions to the
     * front-end user creating a new Region filter.
     */
    private List<Region> subRegions;
    private RegionLevel regionLevel;
}
