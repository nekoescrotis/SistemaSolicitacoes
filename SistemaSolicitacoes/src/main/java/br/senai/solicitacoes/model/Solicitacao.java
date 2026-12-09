package br.senai.solicitacoes.model;

public class Solicitacao {
    private String titulo;
    private String descricao;
    private StatusSolicitacao status;

    public Solicitacao(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = StatusSolicitacao.ABERTA;
    }

    public void iniciarAtendimento() {
        this.status = StatusSolicitacao.EM_ATENDIMENTO;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }
}