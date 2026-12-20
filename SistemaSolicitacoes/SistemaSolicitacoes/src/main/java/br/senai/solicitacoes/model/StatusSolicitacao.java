package br.senai.solicitacoes.model;

// Enum: conjunto fixo de status (evita "strings soltas")
public enum StatusSolicitacao {
    ABERTA,
    EM_ATENDIMENTO,
    PAUSADA,
    CONCLUIDA,
    CANCELADA
}
