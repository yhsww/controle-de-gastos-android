# Requirements: Controle de Gastos

## Introdução

App Android simples para registrar gastos do dia a dia e ver quanto foi gasto no mês.
Os dados ficam só no celular (sem login, sem internet).
Objetivo do projeto: portfólio e estudo de Kotlin, Jetpack Compose, Room e MVVM.

## Fora do escopo

- Login, contas de usuário e sincronização na nuvem
- Receitas (só gastos), orçamentos e metas
- Gráficos avançados, exportar dados

## Requisitos

### Requisito 1: Cadastrar gasto

**História:** Como usuário, quero cadastrar um gasto, para lembrar onde gastei meu dinheiro.

**Critérios de aceite**

1. QUANDO o usuário tocar no botão "+" na tela inicial, O SISTEMA DEVE abrir o formulário de gasto.
2. O formulário DEVE ter: descrição, valor, categoria e data (data de hoje como padrão).
3. QUANDO o usuário salvar com dados válidos, O SISTEMA DEVE guardar o gasto e voltar para a lista.
4. SE a descrição estiver vazia, ENTÃO O SISTEMA DEVE mostrar "Informe a descrição" e não salvar.
5. SE o valor estiver vazio, não for número ou for menor ou igual a zero, ENTÃO O SISTEMA DEVE mostrar "Informe um valor maior que zero" e não salvar.
6. O SISTEMA DEVE aceitar valor com vírgula ou ponto (ex.: `12,50` ou `12.50`).

### Requisito 2: Listar gastos do mês

**História:** Como usuário, quero ver os gastos do mês, para acompanhar meu dinheiro.

**Critérios de aceite**

1. QUANDO o app abrir, O SISTEMA DEVE mostrar os gastos do mês atual, do mais recente para o mais antigo.
2. Cada item DEVE mostrar descrição, categoria, data e valor em reais (ex.: `R$ 12,50`).
3. QUANDO o usuário tocar nas setas de mês, O SISTEMA DEVE mostrar o mês anterior ou o seguinte.
4. SE o mês não tiver gastos, ENTÃO O SISTEMA DEVE mostrar "Nenhum gasto neste mês".

### Requisito 3: Total do mês e total por categoria

**História:** Como usuário, quero ver o total do mês e quanto gastei em cada categoria.

**Critérios de aceite**

1. O SISTEMA DEVE mostrar no topo da lista o total gasto no mês escolhido.
2. O SISTEMA DEVE mostrar o total de cada categoria que teve gasto, da maior para a menor, com uma barra proporcional.
3. QUANDO um gasto for criado, editado ou apagado, os totais DEVEM atualizar sozinhos.

### Requisito 4: Editar e apagar gasto

**História:** Como usuário, quero corrigir ou apagar um gasto lançado errado.

**Critérios de aceite**

1. QUANDO o usuário tocar em um gasto, O SISTEMA DEVE abrir o formulário já preenchido.
2. QUANDO o usuário salvar a edição, O SISTEMA DEVE atualizar o gasto (sem criar outro).
3. QUANDO o usuário tocar no ícone de lixeira de um gasto, O SISTEMA DEVE apagá-lo.

### Requisito 5: Dados guardados no aparelho

1. Os gastos DEVEM continuar salvos depois de fechar e abrir o app.

### Requisito 6: Qualidade

1. As regras (validar valor, somar totais) DEVEM ter testes unitários.
2. O projeto DEVE compilar com `./gradlew assembleDebug` e passar em `./gradlew test`.
3. O README DEVE explicar o que o app faz, a stack e como rodar.
