# Práticas de Testes em Java

Este repositório reúne exercícios, práticas e exemplos de **testes de software em Java**, utilizando JUnit, Maven e Spring Boot.

Os projetos exploram testes unitários, testes de integração, BDD, ATDD, TDD, regras de negócio, testes de fronteira e análise de cobertura com JaCoCo.

## Projetos em Destaque

| Projeto | Tipo | Conteúdo |
| --- | --- | --- |
| [Teste Unitário - Ordem dos Eventos](01_Teste_Unitario_Ordem_Eventos/) | Teste unitário | Validação isolada da ordem numérica e temporal de eventos. |
| [Teste de Integração - Geração de Base](02_Teste_Integracao_Geracao_Base/) | Teste de integração | Validação conjunta entre geração de eventos, exportação CSV e manifesto. |
| [Contratação de Funcionários - Prática](contratacao-funcionario-alunos/) | BDD, ATDD e TDD | Prática de regras de contratação, critérios de aceitação e testes unitários. |
| [Contratação de Funcionários - Gabarito](contratacao-funcionario-gabarito/) | Teste unitário | Exemplo resolvido da prática de contratação por faixa etária. |
| [Prova Prática ATDD](P1-atdd-preprojeto/) | ATDD e TDD | Modelagem, testes JUnit, ciclos RED/GREEN e cobertura com JaCoCo. |
| [Coparticipação de Plano de Saúde](saude-coparticipacao/) | Teste unitário | Cálculo de coparticipação conforme o plano e a franquia anual. |
| [Validação de Senha Forte](validacao-senha-forte/) | Teste unitário | Classificação de senhas conforme comprimento e tipos de caracteres. |

## Conteúdos Abordados

- Testes unitários
- Testes de integração
- JUnit 5
- Maven
- Spring Boot
- BDD (Behavior-Driven Development)
- ATDD (Acceptance Test-Driven Development)
- TDD (Test-Driven Development)
- Ciclos RED, GREEN e REFACTOR
- Padrão AAA: Arrange, Act e Assert
- Testes de fronteira
- Regras de negócio
- Geração de dados sintéticos
- Exportação e validação de arquivos CSV
- Relatórios de cobertura com JaCoCo

## Organização do Repositório

Cada pasta representa um projeto Maven independente, com seu próprio `pom.xml`, código-fonte em `src/main` e testes em `src/test`.

```text
.
├── 01_Teste_Unitario_Ordem_Eventos/
├── 02_Teste_Integracao_Geracao_Base/
├── contratacao-funcionario-alunos/
├── contratacao-funcionario-gabarito/
├── P1-atdd-preprojeto/
├── saude-coparticipacao/
└── validacao-senha-forte/
```

## Temas das Práticas

### Ordem dos Eventos

Testa uma regra isolada: a sequência numérica e a ordem temporal dos eventos precisam ser compatíveis. As versões RED e GREEN demonstram o defeito e a correção da implementação.

### Geração de Base Sintética

Integra um gerador de eventos, um exportador CSV e um gerador de manifesto. O teste verifica se a quantidade registrada no manifesto corresponde à quantidade de registros exportados.

### Contratação de Funcionários

Trabalha regras de contratação por faixa etária, User Story, critérios de aceitação, cenários BDD e casos de teste ATDD. O gabarito apresenta uma solução possível para a prática.

### Coparticipação de Plano de Saúde

Valida o percentual de coparticipação para planos Básico, Executivo e Premium, considerando se a franquia anual foi ultrapassada. Os testes destacam a fronteira entre R$ 1.000,00 e R$ 1.000,01.

### Validação de Senha Forte

Classifica senhas como fracas, médias ou fortes conforme o comprimento e a presença de letras maiúsculas, letras minúsculas, números e caracteres especiais. Os testes cobrem as fronteiras de tamanho e quantidade de critérios.

### Prova Prática ATDD

Aplica o fluxo User Story, critérios de aceitação, BDD, testes JUnit, RED, GREEN e cobertura com JaCoCo, utilizando as camadas `domain` e `service`.

## Tecnologias Utilizadas

- Java 21
- JUnit 5
- Maven
- Spring Boot
- JaCoCo
- IntelliJ IDEA

## Como Executar

Abra a pasta do projeto desejado no IntelliJ IDEA e aguarde a importação como projeto Maven. É necessário utilizar o JDK 21 ou superior.

Também é possível executar os projetos pelo terminal, dentro da pasta correspondente:

```bash
mvn test
```

Nos projetos que possuem Maven Wrapper:

```bash
./mvnw clean test
```

No Windows:

```bat
mvnw.cmd clean test
```

## Execução das Versões RED e GREEN

Nos projetos de demonstração, as versões RED e GREEN estão separadas:

- **RED:** contém uma falha proposital e deve apresentar testes falhando.
- **GREEN:** contém a implementação corrigida e deve apresentar os testes aprovados.

Execute as classes RED e GREEN separadamente. A falha da versão RED é esperada e faz parte da demonstração do ciclo TDD.

## Cobertura de Código

Os projetos com JaCoCo podem gerar relatórios de cobertura com:

```bash
mvn clean test jacoco:report
```

O relatório HTML será criado em:

```text
target/site/jacoco/index.html
```

## Objetivo

Este repositório tem como objetivo registrar práticas de testes de software em Java, demonstrando como regras de negócio podem ser especificadas, implementadas e validadas por meio de testes unitários, testes de integração, BDD, ATDD e TDD.

## Autoria

Desenvolvido como parte dos estudos de testes e qualidade de software.
