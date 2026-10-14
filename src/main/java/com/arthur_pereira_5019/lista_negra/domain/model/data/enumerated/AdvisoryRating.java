package com.arthur_pereira_5019.lista_negra.domain.model.data.enumerated;

import java.util.Comparator;

/**
 * Based upon Brazilian Advisory Rating system, which will be used on the game to filter which topics should
 * be presented/discussed for a certain public of players.
 */
public enum AdvisoryRating {
    GENERAL(0),
    M_10(1),
    M_12(2),
    M_14(3),
    M_16(4),
    M_18(5);

    public final int level;

    AdvisoryRating(int level) {
        this.level = level;
    }
}
