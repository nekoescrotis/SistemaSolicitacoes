
## 1. Objetivo da entrega

Módulo (core) para registro e acompanhamento de solicitações internas de uma planta industrial, feito com Programação Orientada a Objetos, preparado para receber novos tipos de regra com poucas alterações no código existente.

## 2. Tecnologias e requisitos

- Linguagem: Java
- IDE: IntelliJ IDEA 2026.3.1
- Versão/SDK: JDK 17 ou superior (desenvolvido e testado com Temurin 26)
- Como executar (pré-requisitos): IntelliJ IDEA com JDK 17 ou superior configurado. Não usa bibliotecas externas.

## 3. Como executar

1. Abrir a pasta `SistemaSolicitacoes` no IntelliJ IDEA.
2. Abrir o arquivo `src/main/java/br/senai/solicitacoes/app/Main.java`.
3. Clicar no triângulo verde ao lado de `main` e escolher *Run 'Main.main()'*.
4. Resultado esperado: um menu aparece no console. Digite o número da opção e tecle Enter (1 cadastrar, 2 iniciar/retomar atendimento, 3 pausar, 4 concluir, 5 cancelar, 6 a 8 listagens, 9 demonstração automática, 0 sair).

## 4. Demonstração do funcionamento

O fluxo pode ser feito manualmente pelo menu ou automaticamente pela opção 9:

1. Criação de solicitações válidas (status ABERTA).
2. Tentativa de criação com campo obrigatório vazio (validação).
3. Início do atendimento pelo atendente Guts.
4. Pausa e retomada do atendimento.
5. Conclusão e bloqueio de mudanças após CONCLUIDA.
6. Polimorfismo: prioridade pela regra Padrão x regra TI (e `getPerfil()` de cada usuário, na opção 9).
7. Listagem de todas e por status (a listagem por prioridade também existe no menu, opção 8).

## 5. Evidências

Prints da execução do menu (`Main`) no IntelliJ:

- `evidencias/execucao_01_cadastro_valido.png` – cadastro de solicitação com dados obrigatórios (ID gerado, prioridade ALTA, status ABERTA).
- `evidencias/execucao_02_validacao_campo_vazio.png` – validação: tentativa de cadastro com o nome do solicitante vazio, que é recusada com mensagem de erro.
- `evidencias/execucao_03_iniciar_atendimento.png` – início do atendimento, com o atendente Guts associado (EM_ATENDIMENTO).
- `evidencias/execucao_04a_pausar_atendimento.png` – atendimento pausado (PAUSADA).
- `evidencias/execucao_04b_retomar_atendimento.png` – atendimento retomado (EM_ATENDIMENTO).
- `evidencias/execucao_05a_concluir_solicitacao.png` – solicitação concluída (CONCLUIDA).
- `evidencias/execucao_05b_bloqueio_apos_concluida.png` – tentativa de pausar uma solicitação concluída, bloqueada com mensagem de transição inválida.
- `evidencias/execucao_06_polimorfismo_regras.png` – polimorfismo: mesmo título e descrição, prioridade BAIXA na regra Geral e ALTA na regra TI.
- `evidencias/execucao_07_listagens.png` – listagem de todas as solicitações e listagem por status (CONCLUIDA).
- `evidencias/saida_execucao.txt` – saída completa da demonstração automática (opção 9 do menu).

## 6. Referências

- Material da UC (Programação de Aplicativos / POO) – AVA
- Guia de Apoio UML – Aula #3

## 7. Explicação do projeto 

Fiz um sistema de console que registra solicitações de uma fábrica e controla o andamento delas: aberta, em atendimento, pausada, concluída ou cancelada. O atendente usado nos testes é o Guts (Gustavo).

### Por que a classe `Solicitacao` não tem `setStatus`?
Para ninguém conseguir colocar um status inválido. O status só muda por métodos como `pausar()` e `concluir()`, que conferem se aquela mudança é permitida. Isso é encapsulamento.

### Por que existe a interface `RegraPrioridade`?
Cada setor pode ter um jeito diferente de definir prioridade. A `Solicitacao` só chama `definirPrioridade()` e não sabe qual regra está por trás. Se surgir uma regra nova, é só criar outra classe que implemente a interface, sem mexer no resto. Isso é interface com polimorfismo.

### Por que a classe `Usuario` é abstrata?
Solicitante e Atendente têm o nome em comum, então ele fica em uma classe só, da qual os dois herdam. Como um "usuário genérico" não existe no sistema, ela é abstrata.

### Para que servem o `Main` e a `Demonstracao`?
O `Main` mostra o menu no console, onde dá para cadastrar solicitações, mudar o status e fazer as listagens. A `Demonstracao` (opção 9) roda um fluxo automático: cria solicitações, testa a validação com título vazio, faz o Guts atender, pausar e concluir, tenta mudar depois de concluída (e dá erro) e lista por status e prioridade.
