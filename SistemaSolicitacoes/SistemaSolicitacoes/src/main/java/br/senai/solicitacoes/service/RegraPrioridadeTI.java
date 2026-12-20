package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Prioridade;
import br.senai.solicitacoes.model.Solicitacao;

public class RegraPrioridadeTI implements RegraPrioridade {

    @Override
    public Prioridade definirPrioridade(Solicitacao s) {
        String texto = (s.getTitulo() + " " + s.getDescricao()).toLowerCase();

        if (texto.contains("sem acesso") || texto.contains("fora do ar")
                || texto.contains("servidor") || texto.contains("rede")) {
            return Prioridade.ALTA;
        }
        if (texto.contains("lentidão") || texto.contains("instabilidade")) {
            return Prioridade.MEDIA;
        }
        return Prioridade.BAIXA;
    }
}
