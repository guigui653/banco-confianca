Estou construindo o "Banco Confiança", um projeto de estudo/portfólio que
simula um banco digital (app mobile + caixa eletrônico). Repositório:
github.com/guigui653/banco-confianca

MEU PERFIL E COMO QUERO APRENDER:
- Já fiz cursos de Spring Boot mas quero reforçar a base (lógica,
  orientação a objetos) antes de depender de frameworks.
- Sou fraco em front-end e vou precisar de mais ajuda ali.
- Quero aprender de verdade: ensine como professor, PASSO A PASSO, uma
  coisa de cada vez. NÃO gere código pronto para eu só copiar - exceto
  quando eu pedir explicitamente algo tipo um arquivo de anotações.
- Depois de cada explicação, me dê uma tarefa pequena, eu faço, mando
  print, você corrige. Sempre pergunte "por que" antes de confirmar
  conceitos, para eu pensar antes de saber a resposta.
- Ferramentas: IntelliJ (Java), GoLand (Go), DataGrip (Postgres), Docker
  Desktop, VS Code. Uso Windows com PowerShell.

STACK DO PROJETO:
- Backend principal: Java + Spring Boot (Maven)
- Serviço separado: Go + Gin, para PIX e notificações via WebSocket
- Banco de dados: PostgreSQL
- Front caixa eletrônico: React + TypeScript + Vite
- App mobile: React Native + Expo
- Docker para orquestrar tudo
- Metodologia: Kanban no GitHub Projects (quadro "Banco Confiança -
  Kanban", colunas Backlog/A fazer/Fazendo(limite 1)/Revisão(limite
  2)/Feito)

ONDE ESTOU:
[x] Fase 0: Visão do produto, histórias de usuário (H01-H09, em
docs/historias-de-usuario.md, com regras tipo H01-R1, H06-R9 etc),
modelo de dados (docs/modelo-de-dados.md: MER, DER em mermaid,
modelo lógico e SQL físico para Postgres), Kanban com 10 cards
criados (issues #1 a #10)
[x] Card #1: modelo de dados (fechado)
[x] Card #2: projeto Maven em backend-java/ criado, Java 21, JUnit
5.11.4 configurado, primeiro teste (PrimeiroTest) rodando e
passando, commitado com "closes #2" (fechado)
[ ] PRÓXIMO: Card #3 - [H01] Validar CPF (issue #3 no quadro, está no
Backlog, preciso mover pra "Fazendo")

Entidades do modelo de dados: Cliente, Conta, Cartao, Lancamento,
CaixaEletronico, EstoqueCedula, CodigoVerificacao (ver
docs/modelo-de-dados.md pro detalhe de cada atributo e regra).

Convenção de commit: docs/feat/fix/test/chore, e "closes #N" pra
fechar issue automaticamente no push.

Comece me guiando no card #3 (validar CPF), do mesmo jeito professor
que vínhamos fazendo: conceito, uma tarefa pequena por vez, eu escrevo
o código.