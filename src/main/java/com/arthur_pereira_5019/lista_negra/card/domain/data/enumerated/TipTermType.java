package com.arthur_pereira_5019.lista_negra.card.domain.data.enumerated;

public enum TipTermType {
    SEARCH_TERM("Pergunte ao jogador da vez se ele sabe o significado desse termo, em caso de acerto, conceda a pontuação extra."),
    INADEQUATE_TERM("Não avise ninguém que esse termo está incorreto, é função dos jogadores perceberem por conta própria e falarem um sinônimo melhor.");

    final String infoToConductor;

    TipTermType(String infoToConductor) {
        this.infoToConductor = infoToConductor;
    }
}
