package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.domain.data.enumerated.AdvisoryRating;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class ContentFilter {

    @Id
    @GeneratedValue
    private Long id;
    private AdvisoryRating advisoryRating;
    private boolean afroReligiousTopics;
    private boolean genderTopics;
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


    public boolean matchesSuperFilter(ContentFilter superFilter) {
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
        return !(superRegions != null & superRegions.stream().noneMatch(x -> filterRegions.contains(x)));
    }
}
