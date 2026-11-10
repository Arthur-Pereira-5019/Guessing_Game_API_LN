package com.arthur_pereira_5019.lista_negra.card.domain.entity;

import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.common.domain.model.StudyMaterial;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class GenericCardWithMaterial extends GenericCard{

    @ManyToOne
    private StudyMaterial studyMaterial;

    protected GenericCardWithMaterial() {
    }

    public GenericCardWithMaterial(ContentFilter contentFilter, StudyMaterial studyMaterial) {
        super(contentFilter);
        this.studyMaterial = studyMaterial;
    }

    public StudyMaterial getStudyMaterial() {
        return studyMaterial;
    }

    public void setStudyMaterial(StudyMaterial studyMaterial) {
        this.studyMaterial = studyMaterial;
    }
}
