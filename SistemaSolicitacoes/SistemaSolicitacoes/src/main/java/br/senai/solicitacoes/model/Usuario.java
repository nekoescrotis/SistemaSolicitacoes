package br.senai.solicitacoes.model;

// Classe abstrata: guarda o que é comum a Solicitante e Atendente.
// Não dá para fazer "new Usuario()", só das filhas.
public abstract class Usuario {
    private final String nome;

    protected Usuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    // Método abstrato: cada filha responde de um jeito (polimorfismo)
    public abstract String getPerfil();
}
