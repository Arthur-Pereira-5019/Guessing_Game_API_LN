package com.arthur_pereira_5019.lista_negra.card.domain.model;

import com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated.CardCategory;
import com.arthur_pereira_5019.lista_negra.common.domain.data.data_object.Name;
import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.common.domain.model.StudyMaterial;
import jakarta.persistence.*;

import java.util.List;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.CardPolicy.*;

public class BasicCard extends GenericCardWithMaterial{
    @Embedded
    private Name cardName;

    @ElementCollection
    private List<Name> otherNames;

    @OneToMany
    private List<Tip> tips;

    @Enumerated
    private CardCategory cardCategory;

    @Column
    private int difficulty;

    public BasicCard(ContentFilter contentFilter, StudyMaterial studyMaterial, CardCategory cardCategory, int difficulty, Name cardName, List<Name> otherNames, List<Tip> tips) {
        super(contentFilter, studyMaterial);
        this.cardCategory = cardCategory;
        setDifficulty(difficulty);
        this.cardName = cardName;
        setOtherNames(otherNames);
        setTips(tips);
    }

    protected BasicCard() {
    }

    public boolean isHard() {
        return difficulty > 0;
    }

    public CardCategory getCardCategory() {
        return cardCategory;
    }

    public void setCardCategory(CardCategory cardCategory) {
        this.cardCategory = cardCategory;
    }

    public Name getCardName() {
        return cardName;
    }

    public void setCardName(Name cardName) {
        this.cardName = cardName;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        if(difficulty < 0) {
            throw new DomainException("Card difficulty must be non-negative!");
        }
        if(difficulty > MAXIMUM_CARD_DIFFICULTY) {
            throw new DomainException("Card difficulty must be at last of "+MAXIMUM_CARD_DIFFICULTY+"!");
        }
        this.difficulty = difficulty;
    }

    public List<Name> getOtherNames() {
        return otherNames;
    }

    public void setOtherNames(List<Name> otherNames) {
        if(otherNames.size() == MAXIMUM_ALTERNATIVE_NAMES) {
            throw new DomainException("Card cannot have more than "+MAXIMUM_ALTERNATIVE_NAMES+" alternative names!");
        }
        this.otherNames = otherNames;
    }

    public List<Tip> getTips() {
        return tips;
    }

    public void setTips(List<Tip> tips) {
        if(tips.size() == MAXIMUM_NUMBER_OF_TIPS) {
            throw new DomainException("Card cannot have more than "+MAXIMUM_NUMBER_OF_TIPS+" tips!");
        }
        this.tips = tips;
    }
}
