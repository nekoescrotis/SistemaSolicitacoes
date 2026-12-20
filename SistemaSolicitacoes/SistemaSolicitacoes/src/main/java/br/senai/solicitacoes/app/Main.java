package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.*;
import br.senai.solicitacoes.service.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GerenciadorSolicitacao gerenciador = new GerenciadorSolicitacao();
    private static final Atendente guts = new Atendente("Guts", "TI");

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> iniciarAtendimento();
                    case 3 -> pausar();
                    case 4 -> concluir();
                    case 5 -> cancelar();
                    case 6 -> imprimir(gerenciador.listarTodas());
                    case 7 -> listarPorStatus();
                    case 8 -> listarPorPrioridade();
                    case 9 -> Demonstracao.executar();
                    case 0 -> System.out.println("Encerrando...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                // Erros de regra do domínio chegam aqui como mensagem
                System.out.println("ERRO: " + e.getMessage());
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== SISTEMA DE SOLICITAÇÕES INTERNAS =====");
        System.out.println("1 - Cadastrar solicitação");
        System.out.println("2 - Iniciar/retomar atendimento (atendente: " + guts.getNome() + ")");
        System.out.println("3 - Pausar atendimento");
        System.out.println("4 - Concluir solicitação");
        System.out.println("5 - Cancelar solicitação");
        System.out.println("6 - Listar todas");
        System.out.println("7 - Listar por status");
        System.out.println("8 - Listar por prioridade");
        System.out.println("9 - Executar demonstração automática");
        System.out.println("0 - Sair");
    }

    private static void cadastrar() {
        String nome = lerTexto("Nome do solicitante: ");
        String setor = lerTexto("Setor: ");
        String titulo = lerTexto("Título: ");
        String descricao = lerTexto("Descrição: ");
        int tipo = lerInteiro("Tipo (1 = Geral, 2 = TI): ");

        // Polimorfismo: a regra escolhida muda a prioridade calculada
        RegraPrioridade regra = (tipo == 2) ? new RegraPrioridadeTI() : new RegraPrioridadePadrao();

        Solicitante solicitante = new Solicitante(nome, setor);
        Solicitacao s = gerenciador.registrar(titulo, descricao, solicitante, regra);
        System.out.println("Cadastrada: " + s);
    }

    private static void iniciarAtendimento() {
        Solicitacao s = buscar();
        s.iniciarAtendimento(guts);
        System.out.println("Atualizada: " + s);
    }

    private static void pausar() {
        Solicitacao s = buscar();
        s.pausar();
        System.out.println("Atualizada: " + s);
    }

    private static void concluir() {
        Solicitacao s = buscar();
        s.concluir();
        System.out.println("Atualizada: " + s);
    }

    private static void cancelar() {
        Solicitacao s = buscar();
        s.cancelar();
        System.out.println("Atualizada: " + s);
    }

    private static void listarPorStatus() {
        System.out.println("Status: 1-ABERTA 2-EM_ATENDIMENTO 3-PAUSADA 4-CONCLUIDA 5-CANCELADA");
        int n = lerInteiro("Escolha: ");
        StatusSolicitacao[] valores = StatusSolicitacao.values();
        if (n < 1 || n > valores.length) {
            System.out.println("Opção inválida.");
            return;
        }
        imprimir(gerenciador.listarPorStatus(valores[n - 1]));
    }

    private static void listarPorPrioridade() {
        System.out.println("Prioridade: 1-BAIXA 2-MEDIA 3-ALTA");
        int n = lerInteiro("Escolha: ");
        Prioridade[] valores = Prioridade.values();
        if (n < 1 || n > valores.length) {
            System.out.println("Opção inválida.");
            return;
        }
        imprimir(gerenciador.listarPorPrioridade(valores[n - 1]));
    }

    // ---------- Auxiliares ----------

    private static Solicitacao buscar() {
        int id = lerInteiro("ID da solicitação: ");
        Solicitacao s = gerenciador.buscarPorId(id);
        if (s == null) {
            throw new IllegalArgumentException("Solicitação #" + id + " não encontrada.");
        }
        return s;
    }

    private static void imprimir(List<Solicitacao> lista) {
        if (lista.isEmpty()) {
            System.out.println("(nenhuma solicitação)");
        }
        for (Solicitacao s : lista) {
            System.out.println(s);
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // vira "opção inválida"
        }
    }
}
