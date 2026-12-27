Banco Confiança: Modelo de Dados
O modelo de dados descreve o que o sistema guarda e como essas informações se ligam.
Ele é feito em três níveis, do mais simples ao mais detalhado:
Nível	O que mostra	Neste documento
Conceitual (MER)	As entidades e os relacionamentos, sem detalhes técnicos	Seção 1
Diagrama (DER)	O desenho do MER, com os atributos	Seção 2
Lógico	As tabelas, colunas, tipos e chaves	Seção 3
Físico	O script SQL que cria as tabelas no PostgreSQL	Seção 4
---
1. Modelo conceitual (MER)
   Entidades
   Entidade	O que representa
   Cliente	A pessoa dona da conta.
   Conta	Onde fica o saldo.
   Cartão	Usado para entrar no caixa eletrônico.
   Lançamento	Cada movimentação da conta. O conjunto forma o extrato.
   Caixa Eletrônico	O terminal onde o cliente saca e deposita.
   Estoque de Cédula	Quantas notas de cada valor um caixa possui.
   Código de Verificação	Código de 6 dígitos enviado por e-mail para desbloqueio.
   Relacionamentos
   Relacionamento	Cardinalidade	Leitura
   Cliente possui Conta	1 : 1	Um cliente tem exatamente uma conta (H01-R2).
   Conta possui Cartão	1 : 1	Uma conta tem exatamente um cartão (H01-R10).
   Conta registra Lançamento	1 : N	Uma conta tem vários lançamentos.
   Cliente recebe Código de Verificação	1 : N	Um cliente pode receber vários códigos ao longo do tempo.
   Caixa Eletrônico armazena Estoque de Cédula	1 : N	Um caixa tem uma linha de estoque para cada tipo de nota.
   Caixa Eletrônico origina Lançamento	1 : N (opcional)	Saques e depósitos indicam em qual caixa aconteceram. Transferências não.
---
2. Diagrama Entidade-Relacionamento (DER)
```mermaid
erDiagram
    CLIENTE ||--|| CONTA : "possui"
    CONTA ||--|| CARTAO : "possui"
    CONTA ||--o{ LANCAMENTO : "registra"
    CLIENTE ||--o{ CODIGO_VERIFICACAO : "recebe"
    CAIXA_ELETRONICO ||--o{ ESTOQUE_CEDULA : "armazena"
    CAIXA_ELETRONICO |o--o{ LANCAMENTO : "origina"

    CLIENTE {
        bigint id PK
        varchar nome
        char cpf UK
        date data_nascimento
        varchar email UK
        varchar telefone
        varchar senha_hash
        int tentativas_login_falhas
        timestamptz bloqueado_ate
        timestamptz criado_em
    }
    CONTA {
        bigint id PK
        bigint cliente_id FK, UK
        char agencia
        varchar numero UK
        numeric saldo
        timestamptz criado_em
    }
    CARTAO {
        bigint id PK
        bigint conta_id FK, UK
        char numero UK
        varchar senha_hash
        int tentativas_falhas
        boolean bloqueado
        timestamptz criado_em
    }
    LANCAMENTO {
        bigint id PK
        bigint conta_id FK
        varchar tipo
        numeric valor
        numeric saldo_apos
        bigint conta_contraparte_id FK
        bigint caixa_eletronico_id FK
        timestamptz criado_em
    }
    CAIXA_ELETRONICO {
        bigint id PK
        varchar identificacao UK
        varchar localizacao
        boolean ativo
        timestamptz criado_em
    }
    ESTOQUE_CEDULA {
        bigint id PK
        bigint caixa_eletronico_id FK
        int valor_cedula
        int quantidade
    }
    CODIGO_VERIFICACAO {
        bigint id PK
        bigint cliente_id FK
        char codigo
        varchar finalidade
        timestamptz expira_em
        boolean usado
        timestamptz criado_em
    }
```
Como ler as linhas do diagrama (notação "pé de galinha"):
Símbolo	Significado
`||`	exatamente um
`o{`	zero ou muitos
`|o`	zero ou um
Legenda das chaves: `PK` = chave primária (o "RG" da linha) · `FK` = chave estrangeira (aponta para outra tabela) · `UK` = valor único (não pode repetir).
---
3. Modelo lógico
   cliente
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK, gerado automaticamente
   nome	VARCHAR(150)	obrigatório	H01
   cpf	CHAR(11)	obrigatório, único, só dígitos	H01-R1, H01-R2
   data_nascimento	DATE	obrigatório	H01-R4
   email	VARCHAR(150)	obrigatório, único	H01-R3, H02-R1
   telefone	VARCHAR(20)	obrigatório	H01
   senha_hash	VARCHAR(255)	obrigatório	H01-R5, SEG-1
   tentativas_login_falhas	INTEGER	obrigatório, padrão 0, não negativo	H02-R3
   bloqueado_ate	TIMESTAMPTZ	opcional (vazio = não bloqueado)	H02-R3
   criado_em	TIMESTAMPTZ	obrigatório, padrão "agora"
   conta
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   cliente_id	BIGINT	FK → cliente, obrigatório, único	H01-R2 (1 conta por cliente)
   agencia	CHAR(4)	obrigatório, padrão '0001'
   numero	VARCHAR(10)	obrigatório, único
   saldo	NUMERIC(15,2)	obrigatório, padrão 0, nunca negativo	H01-R9, H04-R2, GER-1
   criado_em	TIMESTAMPTZ	obrigatório
   cartao
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   conta_id	BIGINT	FK → conta, obrigatório, único	1 cartão por conta
   numero	CHAR(16)	obrigatório, único	H01-R10, H03-R1
   senha_hash	VARCHAR(255)	obrigatório	H01-R6, SEG-1
   tentativas_falhas	INTEGER	obrigatório, padrão 0	H03-R2
   bloqueado	BOOLEAN	obrigatório, padrão falso	H03-R2, H03-R3
   criado_em	TIMESTAMPTZ	obrigatório
   lancamento
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   conta_id	BIGINT	FK → conta, obrigatório
   tipo	VARCHAR(30)	DEPOSITO, SAQUE, TRANSFERENCIA_ENVIADA, TRANSFERENCIA_RECEBIDA ou ESTORNO	H08-R5, H08-R6
   valor	NUMERIC(15,2)	obrigatório, maior que zero	H05-R1, H06-R1, H07-R1
   saldo_apos	NUMERIC(15,2)	obrigatório	H08-R5
   conta_contraparte_id	BIGINT	FK → conta, opcional	H07-R8 (a outra conta da transferência)
   caixa_eletronico_id	BIGINT	FK → caixa_eletronico, opcional	Saque e depósito
   criado_em	TIMESTAMPTZ	obrigatório	H08-R2 a H08-R4
   caixa_eletronico
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   identificacao	VARCHAR(20)	obrigatório, único (ex.: ATM-001)
   localizacao	VARCHAR(150)	obrigatório
   ativo	BOOLEAN	obrigatório, padrão verdadeiro
   criado_em	TIMESTAMPTZ	obrigatório
   estoque_cedula
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   caixa_eletronico_id	BIGINT	FK → caixa_eletronico, obrigatório
   valor_cedula	INTEGER	obrigatório, maior que zero	H06-R2
   quantidade	INTEGER	obrigatório, padrão 0, não negativo	H06-R9
   único: (caixa_eletronico_id, valor_cedula)	uma linha por nota em cada caixa
   codigo_verificacao
   Coluna	Tipo	Restrições	Regra
   id	BIGINT	PK
   cliente_id	BIGINT	FK → cliente, obrigatório
   codigo	CHAR(6)	obrigatório	H02-R4
   finalidade	VARCHAR(30)	DESBLOQUEIO_LOGIN ou DESBLOQUEIO_CARTAO	H02-R4, H03-R3
   expira_em	TIMESTAMPTZ	obrigatório	H02-R5
   usado	BOOLEAN	obrigatório, padrão falso
   criado_em	TIMESTAMPTZ	obrigatório
---
4. Modelo físico (PostgreSQL)
> Versão inicial. Na Fase 2, este script vira uma *migration* dentro do projeto Spring Boot.
```sql
CREATE TABLE cliente (
    id                      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome                    VARCHAR(150) NOT NULL,
    cpf                     CHAR(11)     NOT NULL UNIQUE,
    data_nascimento         DATE         NOT NULL,
    email                   VARCHAR(150) NOT NULL UNIQUE,
    telefone                VARCHAR(20)  NOT NULL,
    senha_hash              VARCHAR(255) NOT NULL,
    tentativas_login_falhas INTEGER      NOT NULL DEFAULT 0 CHECK (tentativas_login_falhas >= 0),
    bloqueado_ate           TIMESTAMPTZ,
    criado_em               TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE conta (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente_id BIGINT        NOT NULL UNIQUE REFERENCES cliente (id),
    agencia    CHAR(4)       NOT NULL DEFAULT '0001',
    numero     VARCHAR(10)   NOT NULL UNIQUE,
    saldo      NUMERIC(15,2) NOT NULL DEFAULT 0 CHECK (saldo >= 0),
    criado_em  TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE TABLE cartao (
    id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    conta_id          BIGINT       NOT NULL UNIQUE REFERENCES conta (id),
    numero            CHAR(16)     NOT NULL UNIQUE,
    senha_hash        VARCHAR(255) NOT NULL,
    tentativas_falhas INTEGER      NOT NULL DEFAULT 0 CHECK (tentativas_falhas >= 0),
    bloqueado         BOOLEAN      NOT NULL DEFAULT FALSE,
    criado_em         TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE caixa_eletronico (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    identificacao VARCHAR(20)  NOT NULL UNIQUE,
    localizacao   VARCHAR(150) NOT NULL,
    ativo         BOOLEAN      NOT NULL DEFAULT TRUE,
    criado_em     TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE estoque_cedula (
    id                  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    caixa_eletronico_id BIGINT  NOT NULL REFERENCES caixa_eletronico (id),
    valor_cedula        INTEGER NOT NULL CHECK (valor_cedula > 0),
    quantidade          INTEGER NOT NULL DEFAULT 0 CHECK (quantidade >= 0),
    UNIQUE (caixa_eletronico_id, valor_cedula)
);

CREATE TABLE lancamento (
    id                   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    conta_id             BIGINT        NOT NULL REFERENCES conta (id),
    tipo                 VARCHAR(30)   NOT NULL CHECK (tipo IN ('DEPOSITO', 'SAQUE',
                             'TRANSFERENCIA_ENVIADA', 'TRANSFERENCIA_RECEBIDA', 'ESTORNO')),
    valor                NUMERIC(15,2) NOT NULL CHECK (valor > 0),
    saldo_apos           NUMERIC(15,2) NOT NULL,
    conta_contraparte_id BIGINT        REFERENCES conta (id),
    caixa_eletronico_id  BIGINT        REFERENCES caixa_eletronico (id),
    criado_em            TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE INDEX idx_lancamento_conta_data ON lancamento (conta_id, criado_em DESC);

CREATE TABLE codigo_verificacao (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente_id BIGINT      NOT NULL REFERENCES cliente (id),
    codigo     CHAR(6)     NOT NULL,
    finalidade VARCHAR(30) NOT NULL CHECK (finalidade IN ('DESBLOQUEIO_LOGIN', 'DESBLOQUEIO_CARTAO')),
    expira_em  TIMESTAMPTZ NOT NULL,
    usado      BOOLEAN     NOT NULL DEFAULT FALSE,
    criado_em  TIMESTAMPTZ NOT NULL DEFAULT now()
);
```
---
5. Decisões de modelagem
   CPF é texto (CHAR), não número. Como número, o CPF `012.345.678-90` perderia o zero da frente e viraria `1234567890`, com 10 dígitos. Além disso, ninguém faz conta com CPF: ele é um identificador, não uma quantidade. O mesmo vale para número do cartão, número da conta e telefone.
   Dinheiro é NUMERIC(15,2), nunca ponto flutuante. `NUMERIC` guarda o valor exato, com 2 casas decimais (GER-1). Tipos como `FLOAT` e `DOUBLE` causam erros de arredondamento (ex.: 0,1 + 0,2 = 0,30000000000000004).
   Senhas são guardadas apenas como hash (SEG-1). O sistema nunca sabe a senha original; ele só compara o hash.
   Cédulas em tabela própria (estoque_cedula). Se surgir uma nota nova (ex.: R$ 200), basta adicionar uma linha, sem mudar a estrutura.
   Tentativas e bloqueio são colunas do cliente e do cartão. O login bloqueia até uma hora (`bloqueado_ate`, data e hora). O cartão bloqueia até ser desbloqueado (`bloqueado`, sim/não).
   Código de verificação em tabela própria. Ele tem informações próprias (expiração, uso) e o cliente pode receber vários.
   O saldo fica na conta e também em cada lançamento (`saldo_apos`). O saldo da conta permite consultar rápido (H04). O `saldo_apos` permite mostrar o extrato com o saldo de cada momento (H08-R5).
   Uma transferência gera dois lançamentos (H07-R8): `TRANSFERENCIA_ENVIADA` na conta de origem e `TRANSFERENCIA_RECEBIDA` na de destino. Cada um aponta para a outra conta em `conta_contraparte_id`.
   Os limites diários de saque são calculados pelos lançamentos (H06-R4, H06-R5). Para saber quantos saques foram feitos hoje e quanto foi sacado, basta somar os lançamentos do tipo `SAQUE` do dia. Não precisa de coluna extra.
   Lançamentos nunca são alterados nem apagados (H08-R6). Uma correção é um novo lançamento do tipo `ESTORNO`.
   O depósito não altera o estoque de cédulas. O envelope do depósito não vai para as gavetas de saque. Quem abastece o caixa é o administrador (fase futura).