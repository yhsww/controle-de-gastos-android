# Guia de estudo: como explicar o código

Leia nesta ordem. Cada passo depende do anterior.

## 1. O caminho de um dado (o mais importante)
Quando você salva um gasto:

1. `ExpenseFormScreen` → botão Salvar chama `viewModel.save()`.
2. `ExpenseFormViewModel.save()` valida com `Money.parseToCents` e chama `repository.save()`.
3. `RoomExpenseRepository.save()` chama `dao.upsert()`.
4. O Room grava no SQLite.
5. O `Flow` de `dao.observeBetween()` emite a nova lista **sozinho**.
6. `ExpenseListViewModel` recalcula o resumo e publica no `uiState`.
7. `ExpenseListScreen` observa `uiState` e redesenha.

Ninguém "manda atualizar a lista": ela reage ao banco. Isso é **programação reativa**.

## 2. Arquivos, do mais simples ao mais complexo

| Ordem | Arquivo | O que entender |
|---|---|---|
| 1 | `data/Category.kt` | `enum class` com propriedades |
| 2 | `data/Expense.kt` | `data class`, `@Entity`, por que centavos |
| 3 | `domain/Money.kt` + `MoneyTest` | `BigDecimal`, retorno `null` para inválido |
| 4 | `domain/MonthSummary.kt` + teste | `groupBy`, `sumOf`, `sortedByDescending` |
| 5 | `data/Converters.kt` | como o Room salva tipos que não conhece |
| 6 | `data/ExpenseDao.kt` | SQL, `suspend`, `Flow` |
| 7 | `data/ExpenseRepository.kt` | interface + implementação (facilita teste) |
| 8 | `GastosApp.kt` | criação das dependências, `by lazy` |
| 9 | `ui/form/ExpenseFormViewModel.kt` | `StateFlow`, `copy`, validação |
| 10 | `ui/list/ExpenseListViewModel.kt` | `flatMapLatest`, `stateIn` |
| 11 | `ui/*/…Screen.kt` | Compose: `Scaffold`, `LazyColumn`, `collectAsStateWithLifecycle` |
| 12 | `ui/AppNavHost.kt` | rotas, argumento `expenseId`, factory de ViewModel |

## 3. Perguntas comuns de entrevista
- **Por que MVVM?** Separa tela de regra. O ViewModel sobrevive à rotação e é testável sem emulador.
- **Por que Repository?** A tela não sabe se o dado vem de banco ou API. No teste, uso um repositório falso.
- **Por que centavos?** `Double` tem erro de arredondamento; `Long` em centavos é exato.
- **Por que `Flow`?** A lista atualiza sozinha quando o banco muda.
- **O que `flatMapLatest` faz?** Quando o mês muda, cancela a consulta antiga e começa a nova.
- **Por que `StateFlow` e não `LiveData`?** É Kotlin puro, funciona com corrotinas e é o padrão atual com Compose.
- **Como você testou?** Regras puras com JUnit; ViewModels com repositório falso e `kotlinx-coroutines-test`.

## 4. Exercícios para fixar
1. Adicionar a categoria "Pets" (só mexe em `Category.kt`).
2. Mostrar quantos gastos o mês tem no cartão do total.
3. Criar o requisito 7 "buscar gasto por descrição" seguindo o [fluxo SDD](SDD.md).
