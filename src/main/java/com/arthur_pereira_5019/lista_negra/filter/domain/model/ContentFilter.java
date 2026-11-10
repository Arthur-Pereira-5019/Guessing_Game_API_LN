package com.arthur_pereira_5019.lista_negra.filter.domain.model;

import com.arthur_pereira_5019.lista_negra.filter.domain.enumerated.AdvisoryRating;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class ContentFilter {

    @Id
    @GeneratedValue
    private Long id;

    @Enumerated
    private AdvisoryRating advisoryRating;

    @Column
    private boolean afroReligiousTopics;

    @Column
    private boolean genderTopics;

    @Column
    private boolean genderSexualityTopics;

    @OneToMany
    private List<Region> filterRegions;

    public ContentFilter(AdvisoryRating advisoryRating, boolean afroReligiousTopics, List<Region> filterRegions, boolean genderSexualityTopics, boolean genderTopics) {
        this.advisoryRating = advisoryRating;
        this.afroReligiousTopics = afroReligiousTopics;
        this.filterRegions = filterRegions;
        this.genderSexualityTopics = genderSexualityTopics;
        this.genderTopics = genderTopics;
    }

    public AdvisoryRating getAdvisoryRating() {
        return advisoryRating;
    }

    public void setAdvisoryRating(AdvisoryRating advisoryRating) {
        this.advisoryRating = advisoryRating;
    }

    public boolean isAfroReligiousTopics() {
        return afroReligiousTopics;
    }

    public void setAfroReligiousTopics(boolean afroReligiousTopics) {
        this.afroReligiousTopics = afroReligiousTopics;
    }

    public List<Region> getFilterRegions() {
        return filterRegions;
    }

    public void setFilterRegions(List<Region> filterRegions) {
        this.filterRegions = filterRegions;
    }

    public boolean isGenderSexualityTopics() {
        return genderSexualityTopics;
    }

    public void setGenderSexualityTopics(boolean genderSexualityTopics) {
        this.genderSexualityTopics = genderSexualityTopics;
    }

    public boolean isGenderTopics() {
        return genderTopics;
    }

    public void setGenderTopics(boolean genderTopics) {
        this.genderTopics = genderTopics;
    }


    /**
     * This method should be called by a higher level object to test if the ContentFilter of that object would allow
     * an object which contains this ContentFilter.<br>
     * For this ContentFilter being allowed on the superFilter it should meet the following criteria: <br>
     * - If the superFilter doesn't accept afro religious topics, this ContentFilter shouldn't accept too;  <br>
     * - If the superFilter doesn't accept gender topics, this ContentFilter shouldn't accept too;  <br>
     * - If the superFilter doesn't accept gender and sexuality topics, this ContentFilter shouldn't accept too;  <br>
     * - This Advisory Rating must be lower than the superFilter Advisory Rating;  <br>
     * - If this ContentFilter have at least one Region, then the superfilter must also have at least one of those Regions;  <br>
     * @param superFilter The ContentFilter used by an object which is trying to accept an object which contains this ContentFilter.
     * @return true if the object with this ContentFilter attached should be accepted on an object with the superFilter attached.
     */
    public boolean isAllowedBy(ContentFilter superFilter) {
        if(!superFilter.isAfroReligiousTopics() && this.afroReligiousTopics) {
            return false;
        }
        if(!superFilter.isGenderTopics() && this.genderTopics) {
            return false;
        }
        if(!superFilter.isGenderSexualityTopics() && this.genderSexualityTopics) {
            return false;
        }
        if(superFilter.getAdvisoryRating().level < this.getAdvisoryRating().level) {
            return false;
        }
        List<Region> superRegions = superFilter.getFilterRegions();
        if(filterRegions.isEmpty()) {
            return true;
        }
        return filterRegions.stream().anyMatch(superRegions::contains);
    }
}
