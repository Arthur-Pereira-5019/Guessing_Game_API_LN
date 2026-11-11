package com.arthur_pereira_5019.lista_negra.filter.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.RegionLevel;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.*;

import java.util.List;

/**
 * Used to characterize expected local knowledge on a Filter.
 */
@Entity
public class Region {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column
    private Name name;

    @ManyToOne()
    private Region superRegion;

    /**
     * List regions that are contained by this bigger region, useful to suggest other regions to the
     * front-end user creating a new Region filter.
     */
    @OneToMany(mappedBy = "superRegion")
    private List<Region> subRegions;

    @Column
    @Enumerated(value = EnumType.ORDINAL)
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

    public void appendRegion(Region region) {
        region.setSuperRegion(this);
        if(region.getRegionLevel().level != regionLevel.level-1) {
            throw new DomainException("A Sub Region may only be appended if it's directly one level above the Super region.");
        }
        subRegions.add(region);
    }

    public boolean removeRegion(Region region) {
        return subRegions.remove(region);
    }

    public List<Region> getSubRegions() {
        return subRegions;
    }

    public void setSubRegions(List<Region> subRegions) {
        this.subRegions = subRegions;
    }

    public Long getId() {
        return id;
    }

    public void setRegionLevel(RegionLevel regionLevel) {
        this.regionLevel = regionLevel;
    }

    public Region getSuperRegion() {
        return superRegion;
    }

    public void setSuperRegion(Region superRegion) {
        this.superRegion = superRegion;
    }
}
