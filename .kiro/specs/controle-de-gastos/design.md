# Design: Controle de Gastos

## Visão geral

App de uma tela de lista e uma tela de formulário.
Arquitetura **MVVM** em 3 camadas, sem bibliotecas de injeção de dependência (para ficar fácil de estudar):

```
UI (Compose)  ->  ViewModel  ->  Repository  ->  Room (SQLite)
   telas          estado da tela    acesso aos dados   banco no celular
```

- A **UI** só desenha o estado e avisa o ViewModel dos cliques.
- O **ViewModel** guarda o estado da tela (`StateFlow`) e aplica as regras.
- O **Repository** esconde de onde vêm os dados (facilita testar com um repositório falso).
- O **Room** salva no SQLite e devolve `Flow`, então a lista atualiza sozinha (Req. 3.3).

## Stack

| Item | Escolha | Por quê |
|---|---|---|
| Linguagem | Kotlin | padrão do Android |
| UI | Jetpack Compose + Material 3 | UI declarativa, menos código |
| Banco | Room | SQLite com menos código e checagem em compilação |
| Estado | ViewModel + StateFlow | sobrevive à rotação da tela |
| Navegação | Navigation Compose | 2 telas: `lista` e `formulario` |
| Testes | JUnit 4 + kotlinx-coroutines-test | regras e ViewModels sem emulador |
| minSdk | 26 | `java.time` (LocalDate) nativo |

## Modelo de dados

Tabela `expenses` (classe `Expense`):

| Campo | Tipo | Observação |
|---|---|---|
| id | Long | chave, gerada automaticamente |
| description | String | |
| amountCents | Long | valor em **centavos** (evita erro de arredondamento do Double) |
| category | Category | enum salvo como texto |
| date | LocalDate | salvo como número de dias (`epochDay`) |

`Category`: Alimentação, Transporte, Moradia, Lazer, Saúde, Educação, Outros.

`Converters` ensina o Room a salvar `LocalDate` e `Category`.

## Componentes

### Camada de dados (`data/`)
- `ExpenseDao`: `observeBetween(inicio, fim): Flow<List<Expense>>`, `getById`, `upsert`, `delete`.
- `AppDatabase`: banco Room (singleton).
- `ExpenseRepository` (interface) e `RoomExpenseRepository` (implementação).
  - `observeMonth(YearMonth)` converte o mês em data inicial e final e chama o DAO.

### Regras (`domain/`)
- `Money.parseToCents(texto): Long?` — aceita `12,50`, `12.50`, `1.234,56`; devolve `null` se inválido ou ≤ 0 (Req. 1.5, 1.6).
- `Money.format(centavos): String` — `R$ 12,50` (Req. 2.2).
- `summarize(gastos): MonthSummary` — total do mês e lista de totais por categoria, do maior para o menor (Req. 3.1, 3.2).

### Telas (`ui/`)
- `ExpenseListViewModel`: guarda o mês escolhido (`MutableStateFlow<YearMonth>`); quando o mês muda, troca a consulta (`flatMapLatest`) e calcula o resumo. Funções: `previousMonth()`, `nextMonth()`, `delete(expense)`.
- `ExpenseListScreen`: seletor de mês, cartão do total, totais por categoria com `LinearProgressIndicator`, lista (`LazyColumn`) e botão "+".
- `ExpenseFormViewModel`: recebe o `expenseId` pela navegação (`SavedStateHandle`). Se existir, carrega o gasto (Req. 4.1). `save()` valida e salva (Req. 1.3–1.5, 4.2).
- `ExpenseFormScreen`: campos de texto, chips de categoria, seletor de data (`DatePickerDialog`).

### Ligação das peças
- `GastosApp` (Application) cria o banco e o repositório uma vez.
- Os ViewModels são criados por um `ViewModelProvider.Factory` simples que pega o repositório do `GastosApp`.

## Tratamento de erros
- Validação no formulário: mensagens embaixo de cada campo; não salva se houver erro.
- Banco: operações em corrotinas (`viewModelScope`), fora da thread principal pelo próprio Room.

## Estratégia de testes
- `MoneyTest`: entradas válidas e inválidas, formatação.
- `MonthSummaryTest`: soma e ordenação por categoria, lista vazia.
- `ExpenseFormViewModelTest`: erros de validação, salvar novo, editar existente (com repositório falso).
- `ExpenseListViewModelTest`: troca de mês, total, apagar (com repositório falso).
