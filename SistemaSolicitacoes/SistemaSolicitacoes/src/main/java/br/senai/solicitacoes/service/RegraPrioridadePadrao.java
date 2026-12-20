package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Prioridade;
import br.senai.solicitacoes.model.Solicitacao;

public class RegraPrioridadePadrao implements RegraPrioridade {

    @Override
    public Prioridade definirPrioridade(Solicitacao s) {
        String texto = (s.getTitulo() + " " + s.getDescricao()).toLowerCase();

        if (texto.contains("urgente") || texto.contains("parado")) {
            return Prioridade.ALTA;
        }
        if (s.getDescricao().length() >= 80) {
            return Prioridade.MEDIA;
        }
        return Prioridade.BAIXA;
    }
}
