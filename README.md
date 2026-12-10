# Controle de Gastos (Android)

App Android simples para registrar gastos e ver quanto foi gasto no mês, por categoria.
Feito com **Kotlin + Jetpack Compose + Room**, em arquitetura **MVVM**, e desenvolvido com **SDD (Spec-Driven Development)** na IDE Kiro.

[![Android CI](https://github.com/yhsww/controle-de-gastos-android/actions/workflows/android.yml/badge.svg)](https://github.com/yhsww/controle-de-gastos-android/actions/workflows/android.yml)

## Funcionalidades

- Cadastrar, editar e apagar gastos (descrição, valor, categoria, data)
- Validação: descrição obrigatória e valor maior que zero (aceita `12,50` ou `12.50`)
- Lista do mês, do mais recente para o mais antigo, com navegação entre meses
- Total do mês e total por categoria com barras proporcionais
- Dados salvos no aparelho (funciona sem internet) e modo escuro automático

## Desenvolvido com SDD (Spec-Driven Development)

Antes de qualquer código, a especificação foi escrita e aprovada em 3 fases:

```
requirements.md  ->  design.md  ->  tasks.md  ->  código (1 commit por tarefa)
   o quê               como          em que ordem
```

- [`requirements.md`](.kiro/specs/controle-de-gastos/requirements.md): 6 requisitos com critérios de aceite (formato EARS)
- [`design.md`](.kiro/specs/controle-de-gastos/design.md): arquitetura, modelo de dados, componentes e testes
- [`tasks.md`](.kiro/specs/controle-de-gastos/tasks.md): 7 tarefas ligadas aos requisitos
- [`docs/SDD.md`](docs/SDD.md): como o fluxo foi seguido e a tabela **requisito → código → teste**

O histórico do Git segue as tarefas: `git log --oneline`.

## Stack

| Camada | Tecnologia |
|---|---|
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Estado | ViewModel, StateFlow, Kotlin Coroutines/Flow |
| Dados | Room (SQLite) |
| Testes | JUnit 4, kotlinx-coroutines-test |
| CI | GitHub Actions (testes + APK) |

## Arquitetura

```
UI (Compose) -> ViewModel -> Repository -> Room (SQLite)
```

```
app/src/main/java/com/yhasmin/gastos/
├── data/      Expense (tabela), Category, ExpenseDao, AppDatabase, ExpenseRepository
├── domain/    Money (parse/format em centavos), summarize (totais do mês)
├── ui/list/   tela de lista + ViewModel
├── ui/form/   tela de formulário + ViewModel
└── ui/        navegação e tema
```

Decisões:
- Valores em **centavos (`Long`)** para não ter erro de arredondamento de `Double`.
- **Sem Hilt/Koin**: dependências criadas em `GastosApp`, para manter o projeto simples.
- Lista **reativa**: o `Flow` do Room atualiza a tela sozinho quando o banco muda.

## Como rodar

Requisitos: Android Studio (ou Kiro + Android SDK) e JDK 17+.

```bash
git clone https://github.com/yhsww/controle-de-gastos-android.git
cd controle-de-gastos-android
./gradlew test            # testes unitários
./gradlew assembleDebug   # gera app/build/outputs/apk/debug/app-debug.apk
```

Ou abra a pasta no Android Studio e clique em **Run**.

## Estudo

[`docs/GUIA-DE-ESTUDO.md`](docs/GUIA-DE-ESTUDO.md) explica o caminho de um dado pelo app, a ordem para ler os arquivos e perguntas comuns de entrevista.

## Licença

MIT
