---
inclusion: always
---
# Estrutura
- `data/`: entidade, DAO, banco Room e repositório.
- `domain/`: regras puras em Kotlin (dinheiro, resumo do mês). Sem Android.
- `ui/<tela>/`: um ViewModel e uma Screen por tela.
- Specs no fluxo SDD ficam em `.kiro/specs/<feature>/` (requirements, design, tasks).
