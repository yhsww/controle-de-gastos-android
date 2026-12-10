# Tasks: Controle de Gastos

- [ ] 1. Criar o projeto Android (Gradle, Compose, Room, Navigation)
  - Pronto quando: `./gradlew assembleDebug` compila um app vazio.
  - _Requisitos: 6.2_

- [ ] 2. Camada de dados com Room
  - [ ] 2.1 `Category`, `Expense` e `Converters`
  - [ ] 2.2 `ExpenseDao` e `AppDatabase`
  - [ ] 2.3 `ExpenseRepository` e `RoomExpenseRepository`
  - Pronto quando: compila e o repositório expõe `observeMonth`, `get`, `save`, `delete`.
  - _Requisitos: 5.1, 2.1_

- [ ] 3. Regras de negócio com testes
  - [ ] 3.1 `Money.parseToCents` e `Money.format` + `MoneyTest`
  - [ ] 3.2 `summarize` + `MonthSummaryTest`
  - Pronto quando: `./gradlew test` passa.
  - _Requisitos: 1.5, 1.6, 2.2, 3.1, 3.2, 6.1_

- [ ] 4. Tela de lista
  - [ ] 4.1 `ExpenseListViewModel` + `ExpenseListViewModelTest`
  - [ ] 4.2 `ExpenseListScreen` (mês, total, categorias, lista, vazio, lixeira)
  - _Requisitos: 2.1–2.4, 3.1–3.3, 4.3_

- [ ] 5. Tela de formulário
  - [ ] 5.1 `ExpenseFormViewModel` + `ExpenseFormViewModelTest`
  - [ ] 5.2 `ExpenseFormScreen` (campos, chips, data)
  - _Requisitos: 1.1–1.6, 4.1, 4.2_

- [ ] 6. Navegação e ligação das peças (`GastosApp`, `MainActivity`, `AppNavHost`)
  - Pronto quando: dá para criar, editar e apagar gasto no app.
  - _Requisitos: 1.1, 1.3, 4.1_

- [ ] 7. README, guia de estudo e CI no GitHub Actions
  - Pronto quando: README explica o app e como rodar; CI roda `test` e `assembleDebug`.
  - _Requisitos: 6.2, 6.3_
