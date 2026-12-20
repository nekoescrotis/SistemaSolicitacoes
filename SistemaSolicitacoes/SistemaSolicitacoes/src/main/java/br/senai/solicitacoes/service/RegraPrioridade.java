package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Prioridade;
import br.senai.solicitacoes.model.Solicitacao;

// Interface: contrato. Qualquer regra nova só precisa implementar este método.
public interface RegraPrioridade {
    Prioridade definirPrioridade(Solicitacao solicitacao);
}
