package br.senai.solicitacoes.model;

public class Atendente extends Usuario {
    private final String area;

    public Atendente(String nome, String area) {
        super(nome);
        if (area == null || area.isBlank()) {
            throw new IllegalArgumentException("Área é obrigatória.");
        }
        this.area = area.trim();
    }

    public String getArea() {
        return area;
    }

    @Override
    public String getPerfil() {
        return "Atendente da área " + area;
    }
}
