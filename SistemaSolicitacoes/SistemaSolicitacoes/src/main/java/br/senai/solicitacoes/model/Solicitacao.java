package br.senai.solicitacoes.model;

import br.senai.solicitacoes.service.RegraPrioridade;

public class Solicitacao {
    private static int proximoId = 1; // gera o id automaticamente

    private final int id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private StatusSolicitacao status;
    private final Solicitante solicitante;
    private Atendente atendente; // fica nulo até iniciar o atendimento

    public Solicitacao(String titulo, String descricao, Solicitante solicitante, RegraPrioridade regra) {
        validarTexto("Título", titulo);
        validarTexto("Descrição", descricao);
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante é obrigatório.");
        }
        if (regra == null) {
            throw new IllegalArgumentException("Regra de prioridade é obrigatória.");
        }

        this.id = proximoId++;
        this.titulo = titulo.trim();
        this.descricao = descricao.trim();
        this.solicitante = solicitante;
        this.status = StatusSolicitacao.ABERTA;
        // Polimorfismo: quem decide a prioridade é a regra recebida
        this.prioridade = regra.definirPrioridade(this);
    }

    // ---------- Mudanças de status (com regras) ----------

    public void iniciarAtendimento(Atendente atendente) {
        if (atendente == null) {
            throw new IllegalArgumentException("Atendente é obrigatório para iniciar o atendimento.");
        }
        if (status != StatusSolicitacao.ABERTA && status != StatusSolicitacao.PAUSADA) {
            throw new IllegalStateException("Transição inválida: " + status + " -> EM_ATENDIMENTO.");
        }
        this.atendente = atendente;
        this.status = StatusSolicitacao.EM_ATENDIMENTO;
    }

    public void pausar() {
        if (status != StatusSolicitacao.EM_ATENDIMENTO) {
            throw new IllegalStateException("Transição inválida: " + status + " -> PAUSADA.");
        }
        this.status = StatusSolicitacao.PAUSADA;
    }

    public void concluir() {
        if (status != StatusSolicitacao.EM_ATENDIMENTO) {
            throw new IllegalStateException("Transição inválida: " + status + " -> CONCLUIDA.");
        }
        this.status = StatusSolicitacao.CONCLUIDA;
    }

    public void cancelar() {
        if (status == StatusSolicitacao.CONCLUIDA || status == StatusSolicitacao.CANCELADA) {
            throw new IllegalStateException("Transição inválida: solicitação já finalizada (" + status + ").");
        }
        this.status = StatusSolicitacao.CANCELADA;
    }

    public void recalcularPrioridade(RegraPrioridade regra) {
        if (regra == null) {
            throw new IllegalArgumentException("Regra de prioridade é obrigatória.");
        }
        this.prioridade = regra.definirPrioridade(this);
    }

    private static void validarTexto(String campo, String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " é obrigatório.");
        }
    }

    // ---------- Getters (não existem setters: ninguém muda o status "por fora") ----------

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusSolicitacao getStatus() { return status; }
    public Solicitante getSolicitante() { return solicitante; }
    public Atendente getAtendente() { return atendente; }

    @Override
    public String toString() {
        return "#" + id + " | " + titulo
                + " | prioridade=" + prioridade
                + " | status=" + status
                + " | solicitante=" + solicitante.getNome()
                + " | atendente=" + (atendente == null ? "-" : atendente.getNome());
    }
}
