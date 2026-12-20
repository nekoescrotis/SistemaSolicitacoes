# Decisões de Modelagem 
## 1. Problema e recorte adotado

### Escopo implementado
- Cadastro de solicitações internas.
- Acompanhamento por status, com transições controladas.
- Associação de solicitante e atendente.
- Listagem e consulta em memória (sem banco).

### Fora do escopo
- Banco de dados: ficou para uma evolução futura, o foco foi o núcleo do domínio.
- Autenticação: os usuários são apenas objetos simulados; o atendente do menu é fixo (Guts).

## 2. Principais decisões OO

### 2.1 Responsabilidades e coesão
- `Solicitacao` guarda os dados e as regras de status, então ninguém consegue deixar uma solicitação em estado inválido.
- `GerenciadorSolicitacao` só armazena e consulta; não conhece as regras de status.
- `Usuario`, `Solicitante` e `Atendente` só representam pessoas.
