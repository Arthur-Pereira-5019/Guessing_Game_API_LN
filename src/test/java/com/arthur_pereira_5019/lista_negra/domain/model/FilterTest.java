package com.arthur_pereira_5019.lista_negra.domain.model;

import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.filter.domain.enumerated.AdvisoryRating;
import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.RegionLevel;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.Region;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


public class FilterTest {
    @Test
    void testMatchingAdvisoryRating() {
        AdvisoryRating ratingSub = AdvisoryRating.M_14;
        AdvisoryRating ratingSuper = AdvisoryRating.M_12;

        ContentFilter contentFilterA = new ContentFilter(ratingSub, false, new ArrayList<>(), false, false);
        ContentFilter contentFilterB = new ContentFilter(ratingSuper, false, new ArrayList<>(), false, false);

        assertTrue(contentFilterA.isAllowedBy(contentFilterA));
        assertFalse(contentFilterA.isAllowedBy(contentFilterB));
        assertTrue(contentFilterB.isAllowedBy(contentFilterA));
        assertTrue(contentFilterB.isAllowedBy(contentFilterB));
    }

    @Test
    void testMatchingAfroReligiousTopics() {

        ContentFilter contentFilterA = new ContentFilter(AdvisoryRating.M_14, true, new ArrayList<>(), false, false);
        ContentFilter contentFilterB = new ContentFilter(AdvisoryRating.M_14, false, new ArrayList<>(), false, false);

        assertTrue(contentFilterA.isAllowedBy(contentFilterA));
        assertFalse(contentFilterA.isAllowedBy(contentFilterB));
        assertTrue(contentFilterB.isAllowedBy(contentFilterA));
        assertTrue(contentFilterB.isAllowedBy(contentFilterB));
    }

    @Test
    void testMatchingGenderTopics() {

        ContentFilter contentFilterA = new ContentFilter(AdvisoryRating.M_14, false, new ArrayList<>(), false, true);
        ContentFilter contentFilterB = new ContentFilter(AdvisoryRating.M_14, false, new ArrayList<>(), false, false);

        assertTrue(contentFilterA.isAllowedBy(contentFilterA));
        assertFalse(contentFilterA.isAllowedBy(contentFilterB));
        assertTrue(contentFilterB.isAllowedBy(contentFilterA));
        assertTrue(contentFilterB.isAllowedBy(contentFilterB));
    }

    @Test
    void testMatchingGenderSexualityTopics() {

        ContentFilter contentFilterA = new ContentFilter(AdvisoryRating.M_14, false, new ArrayList<>(), true, false);
        ContentFilter contentFilterB = new ContentFilter(AdvisoryRating.M_14, false, new ArrayList<>(), false, false);

        assertTrue(contentFilterA.isAllowedBy(contentFilterA));
        assertFalse(contentFilterA.isAllowedBy(contentFilterB));
        assertTrue(contentFilterB.isAllowedBy(contentFilterA));
        assertTrue(contentFilterB.isAllowedBy(contentFilterB));
    }

    @Test
    void testMatchingRegionality() {
        Region salvador = new Region(new Name("Salvador"), RegionLevel.CITY, new ArrayList<>());
        Region recife = new Region(new Name("Recife"), RegionLevel.CITY, new ArrayList<>());
        Region pequenaAfrica = new Region(new Name("Pequena África"), RegionLevel.DISTRICT, new ArrayList<>());

        ArrayList<Region> regionA = new ArrayList<>();
        regionA.add(salvador);
        regionA.add(recife);

        ArrayList<Region> regionB = new ArrayList<>();
        regionB.add(recife);

        ArrayList<Region> regionC = new ArrayList<>();
        regionC.add(pequenaAfrica);

        ArrayList<Region> regionD = new ArrayList<>();

        ContentFilter contentFilterA = new ContentFilter(AdvisoryRating.M_14, false, regionA, false, false);
        ContentFilter contentFilterB = new ContentFilter(AdvisoryRating.M_14, false, regionB, false, false);
        ContentFilter contentFilterC = new ContentFilter(AdvisoryRating.M_14, false, regionC, false, false);
        ContentFilter contentFilterD = new ContentFilter(AdvisoryRating.M_14, false, regionD, false, false);

        assertTrue(contentFilterA.isAllowedBy(contentFilterA));
        assertTrue(contentFilterA.isAllowedBy(contentFilterB));
        assertTrue(contentFilterB.isAllowedBy(contentFilterA));
        assertTrue(contentFilterB.isAllowedBy(contentFilterB));

        assertFalse(contentFilterA.isAllowedBy(contentFilterC));
        assertFalse(contentFilterC.isAllowedBy(contentFilterA));
        assertTrue(contentFilterC.isAllowedBy(contentFilterC));


        assertFalse(contentFilterA.isAllowedBy(contentFilterD));
        assertTrue(contentFilterD.isAllowedBy(contentFilterA));
        assertTrue(contentFilterD.isAllowedBy(contentFilterD));


    }


}
