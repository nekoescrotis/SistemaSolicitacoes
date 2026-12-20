package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.*;
import br.senai.solicitacoes.service.*;

import java.util.List;

public class Demonstracao {

    public static void executar() {
        GerenciadorSolicitacao gerenciador = new GerenciadorSolicitacao();

        Solicitante nicolas = new Solicitante("Nicolas", "Produção");
        Atendente guts = new Atendente("Guts", "TI");

        RegraPrioridade regraPadrao = new RegraPrioridadePadrao();
        RegraPrioridade regraTI = new RegraPrioridadeTI();

        // ---------- EVIDÊNCIA 01: criação válida ----------
        titulo("01 - CRIAÇÃO DE SOLICITAÇÕES");
        Solicitacao s1 = gerenciador.registrar(
                "Troca de lâmpada",
                "Lâmpada queimada no corredor do almoxarifado.",
                nicolas, regraPadrao);
        Solicitacao s2 = gerenciador.registrar(
                "Rede fora do ar",
                "Sem acesso ao sistema, terminais da produção indisponíveis.",
                nicolas, regraTI);
        System.out.println(s1);
        System.out.println(s2);

        // ---------- EVIDÊNCIA 02: validação ----------
        titulo("02 - VALIDAÇÃO (título vazio)");
        try {
            gerenciador.registrar("   ", "Descrição qualquer", nicolas, regraPadrao);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // ---------- EVIDÊNCIA 03: iniciar atendimento ----------
        titulo("03 - INÍCIO DO ATENDIMENTO");
        s2.iniciarAtendimento(guts);
        System.out.println(s2);

        // ---------- EVIDÊNCIA 04: pausar e retomar ----------
        titulo("04 - PAUSAR E RETOMAR");
        s2.pausar();
        System.out.println("Pausada : " + s2);
        s2.iniciarAtendimento(guts);
        System.out.println("Retomada: " + s2);

        // ---------- EVIDÊNCIA 05: concluir e bloquear ----------
        titulo("05 - CONCLUIR E BLOQUEAR");
        s2.concluir();
        System.out.println("Concluída: " + s2);
        try {
            s2.pausar();
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        try {
            s2.cancelar();
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // ---------- EVIDÊNCIA 06: polimorfismo ----------
        titulo("06 - POLIMORFISMO");
        System.out.println("Regra de prioridade (mesma chamada, regras diferentes):");
        Solicitacao teste = gerenciador.registrar(
                "Servidor com lentidão",
                "O servidor de arquivos está com lentidão desde cedo.",
                nicolas, regraPadrao);
        System.out.println("  Regra Padrão -> " + teste.getPrioridade());
        teste.recalcularPrioridade(regraTI);
        System.out.println("  Regra TI     -> " + teste.getPrioridade());

        System.out.println();
        System.out.println("Usuários (mesmo método getPerfil(), respostas diferentes):");
        Usuario[] usuarios = {nicolas, guts};
        for (Usuario u : usuarios) {
            System.out.println("  " + u.getNome() + " -> " + u.getPerfil());
        }

        // ---------- EVIDÊNCIA 07: listagens ----------
        titulo("07 - LISTAGENS");
        System.out.println("Todas:");
        imprimir(gerenciador.listarTodas());
        System.out.println("\nStatus ABERTA:");
        imprimir(gerenciador.listarPorStatus(StatusSolicitacao.ABERTA));
        System.out.println("\nStatus CONCLUIDA:");
        imprimir(gerenciador.listarPorStatus(StatusSolicitacao.CONCLUIDA));
        System.out.println("\nPrioridade ALTA:");
        imprimir(gerenciador.listarPorPrioridade(Prioridade.ALTA));
    }

    private static void titulo(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    private static void imprimir(List<Solicitacao> lista) {
        if (lista.isEmpty()) {
            System.out.println("  (nenhuma)");
        }
        for (Solicitacao s : lista) {
            System.out.println("  " + s);
        }
    }
}
