package br.senai.solicitacoes.model;

public class Solicitante extends Usuario {
    private final String setor;

    public Solicitante(String nome, String setor) {
        super(nome);
        if (setor == null || setor.isBlank()) {
            throw new IllegalArgumentException("Setor é obrigatório.");
        }
        this.setor = setor.trim();
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public String getPerfil() {
        return "Solicitante do setor " + setor;
    }
}
