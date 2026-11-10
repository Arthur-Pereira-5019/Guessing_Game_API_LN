package com.arthur_pereira_5019.lista_negra.card.domain.entity;

import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class GenericCard {
    @Id
    @GeneratedValue
    private Long id;

    @OneToOne
    private ContentFilter contentFilter;

    protected GenericCard() {
    }

    public GenericCard(ContentFilter contentFilter) {
        this.contentFilter = contentFilter;
    }

    public ContentFilter getContentFilter() {
        return contentFilter;
    }

    public void setContentFilter(ContentFilter contentFilter) {
        this.contentFilter = contentFilter;
    }

    public Long getId() {
        return id;
    }
}
