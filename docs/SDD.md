# Como este projeto usou SDD (Spec-Driven Development)

SDD = escrever a **especificação antes do código**. O código passa a ser a implementação de uma spec aprovada, e não o contrário.
Este projeto seguiu o fluxo da IDE **Kiro**, que guarda a spec em `.kiro/specs/<feature>/`.

## As 3 fases

| Fase | Arquivo | Pergunta que responde | Aprovação |
|---|---|---|---|
| 1. Requirements | [`requirements.md`](../.kiro/specs/controle-de-gastos/requirements.md) | **O quê** o app faz? | aprovado antes do design |
| 2. Design | [`design.md`](../.kiro/specs/controle-de-gastos/design.md) | **Como** vai ser feito? | aprovado antes das tasks |
| 3. Tasks | [`tasks.md`](../.kiro/specs/controle-de-gastos/tasks.md) | **Em que ordem** fazer? | aprovado antes de codar |

Depois vem a **execução**: uma tarefa por vez, cada uma com critério de pronto.

### 1. Requirements (o quê)
Cada requisito tem uma **história de usuário** e **critérios de aceite** no formato EARS:

> QUANDO o usuário salvar com dados válidos, O SISTEMA DEVE guardar o gasto e voltar para a lista.

Os critérios são verificáveis: dá para escrever um teste para cada um. Também fica escrito o que está **fora do escopo** (login, nuvem), o que evita o projeto crescer sem controle.

### 2. Design (como)
Decide arquitetura (MVVM), stack, modelo de dados e estratégia de testes, **ligando cada componente aos requisitos**.
Exemplo: `Money.parseToCents` existe por causa dos requisitos 1.5 e 1.6.

### 3. Tasks (ordem)
Lista de tarefas pequenas, cada uma com critério de pronto e os requisitos que atende (`_Requisitos: 1.5, 1.6_`).

### 4. Execução
- Uma tarefa = um commit. O histórico do Git mostra a spec sendo implementada (`git log --oneline`).
- Ao terminar, a tarefa é marcada `[x]` no `tasks.md`.
- Os testes provam os critérios de aceite (veja a tabela abaixo).

## Rastreabilidade: requisito → código → teste

| Requisito | Código | Teste |
|---|---|---|
| 1.3–1.5 Validar e salvar gasto | `ExpenseFormViewModel.save()` | `ExpenseFormViewModelTest` |
| 1.6 Vírgula ou ponto | `Money.parseToCents` | `MoneyTest` |
| 2.1 Gastos do mês, mais recente primeiro | `ExpenseDao.observeBetween`, `ExpenseListViewModel` | `ExpenseListViewModelTest` |
| 2.2 Valor em reais | `Money.format` | `MoneyTest` |
| 2.3 Trocar de mês | `previousMonth()` / `nextMonth()` | `ExpenseListViewModelTest` |
| 3.1–3.2 Total e total por categoria | `summarize()` | `MonthSummaryTest` |
| 3.3 Totais atualizam sozinhos | `Flow` do Room + `flatMapLatest` | `ExpenseListViewModelTest` (apagar) |
| 4.1–4.2 Editar sem duplicar | `ExpenseFormViewModel` (id) + `@Upsert` | `ExpenseFormViewModelTest` |
| 4.3 Apagar | `ExpenseListViewModel.delete()` | `ExpenseListViewModelTest` |
| 5.1 Dados salvos | Room (`AppDatabase`) | manual no aparelho |

## Por que usar SDD (para explicar numa entrevista)
- **Menos retrabalho:** dúvidas são resolvidas no papel, não no código.
- **Escopo claro:** o que não está na spec não entra.
- **Testes nascem da spec:** cada critério de aceite vira um teste.
- **Funciona bem com IA:** a spec dá contexto preciso para o agente (Kiro, Claude) gerar código certo, e o humano aprova cada fase.

## Como mudar o app usando SDD
1. Edite `requirements.md` com o novo requisito (ex.: "Requisito 7: buscar gasto").
2. Atualize `design.md` (que componente muda?).
3. Adicione as tarefas em `tasks.md`.
4. Implemente uma tarefa por vez, com teste, e marque `[x]`.
