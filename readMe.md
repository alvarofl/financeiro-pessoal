API REST para controle financeiro pessoal com foco em performance, modelagem de dados e regras de negócio reais.
Este projeto vai além de um CRUD simples, implementando relatórios agregados, limites por categoria e análise de gastos, utilizando boas práticas com Spring Boot, JPA e Spring Security.
 
 Tecnologias: Java 21
  Objetivo
Construir uma API robusta para gerenciamento financeiro pessoal, com:
 Controle de receitas e despesas
 
 Conceitos aplicados
Arquitetura em camadas (Controller, Service, Repository, Domain)
 
 
 Funcionalidades
 Transações
Cadastro de receitas e despesas
 
 Relatórios
Total mensal de receitas e despesas 
 Metas financeiras
Definição de limite de gastos por categoria
 
 Dashboard (API) 
Resumo financeiro do mês atual
 
 Segurança
Autenticação via JWT
 
 
🗂️ Estrutura do projeto
src/main/java/com/seuprojeto
├── controller
├── service
├── domain
│   ├── entity
│   └── dto
├── repository
├── security
├── config
└── exception

regras de negócios:
Não permitir gasto acima do limite da categoria
 quanto a pessoa pode estar economisando, com a nova isenção do ir mensal;
 Bloqueio de transações futuras inconsistentes
 Não permitir lançamento de despesas em datas futuras que comprometam saldo projetado negativo
Regra de recorrência inteligente
→ Transações recorrentes (ex: aluguel, assinatura) são automaticamente replicadas e consideradas nos relatórios futuros

Score financeiro do usuário
 O sistema calcula um score baseado em:
percentual de economia mensal

Detecção de anomalias de gasto
 Identifica gastos fora do padrão do usuário (ex: aumento repentino em determinada categoria)
  Testes
Testes unitários com JUnit