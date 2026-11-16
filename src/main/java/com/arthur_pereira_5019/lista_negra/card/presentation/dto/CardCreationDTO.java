package com.arthur_pereira_5019.lista_negra.card.presentation.dto;

import com.arthur_pereira_5019.lista_negra.filter.domain.model.ContentFilter;
import com.arthur_pereira_5019.lista_negra.filter.presentation.dto.ContentFilterCreationDTO;

public class CardCreationDTO {
    private ContentFilterCreationDTO contentFilterCreationDTO;

    public CardCreationDTO(ContentFilterCreationDTO contentFilterCreationDTO) {
        this.contentFilterCreationDTO = contentFilterCreationDTO;
    }

    public ContentFilterCreationDTO getContentFilter() {
        return contentFilterCreationDTO;
    }

    public void setContentFilter(ContentFilterCreationDTO contentFilterCreationDTO) {
        this.contentFilterCreationDTO = contentFilterCreationDTO;
    }
}
