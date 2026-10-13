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

    protected Region() {
    }

    public Region(Name name, RegionLevel regionLevel, List<Region> subRegions) {
        this.name = name;
        this.regionLevel = regionLevel;
        this.subRegions = subRegions;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public RegionLevel getRegionLevel() {
        return regionLevel;
    }

    public void setRegionLevel(RegionLevel regionLevel) {
        this.regionLevel = regionLevel;
    }

    public List<Region> getSubRegions() {
        return subRegions;
    }

    public void setSubRegions(List<Region> subRegions) {
        this.subRegions = subRegions;
    }
}
