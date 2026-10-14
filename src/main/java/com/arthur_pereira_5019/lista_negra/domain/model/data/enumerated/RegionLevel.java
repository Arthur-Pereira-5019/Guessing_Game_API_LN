package com.arthur_pereira_5019.lista_negra.domain.model.data.enumerated;

public enum RegionLevel {
    NEIGHBOURHOOD(0),
    DISTRICT(1),
    CITY(2),
    REGION(3),
    STATE(4),
    COUNTRY(5);

    public final int level;

    RegionLevel(int level) {
        this.level = level;
    }
}
