package com.arthur_pereira_5019.lista_negra.card.domain.data.data_object;

import com.arthur_pereira_5019.lista_negra.common.infrastructure.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import static com.arthur_pereira_5019.lista_negra.card.domain.policy.TipPolicy.TIP_MAXIMUM_LENGTH;

@Embeddable
public class TipText {
    @Column(length = TIP_MAXIMUM_LENGTH)
    private String baseText;

    public TipText(String baseText) {
        trimAndSetBaseText(baseText);
    }

    protected TipText() {
    }

    public String getBaseText() {
        return baseText;
    }

    public void setBaseText(String baseText) {
        this.baseText = baseText;
    }

    public void trimAndSetBaseText(String baseText) {
        if(baseText == null || baseText.isBlank()) {
            throw new DomainException("Base tip text cannot be null or blank!");
        }
        baseText = baseText.trim();
        if(baseText.length() > TIP_MAXIMUM_LENGTH) {
            throw new DomainException("Base tip text is way too long, should have at last "+TIP_MAXIMUM_LENGTH+" characters!");
        }
        this.baseText = baseText;
    }
}
