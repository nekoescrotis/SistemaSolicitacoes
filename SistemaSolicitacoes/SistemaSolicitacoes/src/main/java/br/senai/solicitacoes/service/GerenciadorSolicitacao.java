package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Prioridade;
import br.senai.solicitacoes.model.Solicitacao;
import br.senai.solicitacoes.model.Solicitante;
import br.senai.solicitacoes.model.StatusSolicitacao;

import java.util.ArrayList;
import java.util.List;

// Guarda as solicitações em memória (lista) e faz as consultas.
public class GerenciadorSolicitacao {
    private final List<Solicitacao> solicitacoes = new ArrayList<>();

    public Solicitacao registrar(String titulo, String descricao, Solicitante solicitante, RegraPrioridade regra) {
        Solicitacao s = new Solicitacao(titulo, descricao, solicitante, regra);
        solicitacoes.add(s);
        return s;
    }

    public Solicitacao buscarPorId(int id) {
        for (Solicitacao s : solicitacoes) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Solicitacao> listarTodas() {
        return new ArrayList<>(solicitacoes); // cópia: protege a lista original
    }

    public List<Solicitacao> listarPorStatus(StatusSolicitacao status) {
        List<Solicitacao> resultado = new ArrayList<>();
        for (Solicitacao s : solicitacoes) {
            if (s.getStatus() == status) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    public List<Solicitacao> listarPorPrioridade(Prioridade prioridade) {
        List<Solicitacao> resultado = new ArrayList<>();
        for (Solicitacao s : solicitacoes) {
            if (s.getPrioridade() == prioridade) {
                resultado.add(s);
            }
        }
        return resultado;
    }
}
