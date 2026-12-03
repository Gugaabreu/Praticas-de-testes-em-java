# Práticas de Testes em Java

Este repositório reúne exercícios, práticas e exemplos de **testes de software em Java**, utilizando JUnit, Maven e Spring Boot.

Os projetos exploram diferentes abordagens de desenvolvimento e validação de software, incluindo testes unitários, testes de integração, BDD, ATDD, TDD e análise de cobertura com JaCoCo.

## Projetos em Destaque

| Projeto | Tipo | Conteúdo |
| --- | --- | --- |
| [Teste Unitário - Ordem dos Eventos](01_Teste_Unitario_Ordem_Eventos/) | Teste unitário | Verificação isolada da ordem numérica e temporal de eventos. |
| [Teste de Integração - Geração de Base](02_Teste_Integracao_Geracao_Base/) | Teste de integração | Validação conjunta entre geração de eventos, exportação CSV e criação de manifesto. |
| [Contratação de Funcionários - Prática](contratacao-funcionario-alunos/) | BDD, ATDD e TDD | Prática de definição de regras, casos de teste e implementação de uma regra de contratação. |
| [Contratação de Funcionários - Gabarito](contratacao-funcionario-gabarito/) | Teste unitário | Exemplo resolvido da prática de contratação de funcionários. |
| [Prova Prática ATDD](P1-atdd-preprojeto/) | ATDD e TDD | Projeto de modelagem, testes JUnit, ciclos RED/GREEN e cobertura com JaCoCo. |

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
- Geração de dados sintéticos
- Exportação e validação de arquivos CSV
- Relatórios de cobertura com JaCoCo

## Diferença entre os Projetos

### Teste Unitário

O projeto de ordem dos eventos testa uma regra isolada, sem banco de dados, API ou arquivos externos. A implementação RED possui uma falha proposital e a implementação GREEN contém a correção.

### Teste de Integração

O projeto de geração de base verifica a comunicação entre componentes diferentes: geração de eventos, exportação para CSV e criação de um manifesto. O teste confirma se a quantidade registrada no manifesto corresponde à quantidade exportada.

### BDD, ATDD e TDD

Os projetos de contratação de funcionários trabalham o fluxo completo:

```text
Regra de negócio → User Story → BDD → ATDD → TDD → Implementação
```

As práticas utilizam regras de contratação por faixa etária, critérios de aceitação, cenários BDD, casos de teste e implementação incremental.

### Prova Prática ATDD

O projeto da prova apresenta uma estrutura com as camadas `domain` e `service`, testes JUnit, evidências dos ciclos RED e GREEN e relatório de cobertura gerado pelo JaCoCo.

## Estrutura do Repositório

```text
.
├── 01_Teste_Unitario_Ordem_Eventos/
├── 02_Teste_Integracao_Geracao_Base/
├── contratacao-funcionario-alunos/
├── contratacao-funcionario-gabarito/
└── P1-atdd-preprojeto/
```

Cada pasta é um projeto Maven independente, com seu próprio `pom.xml`, código-fonte em `src/main` e testes em `src/test`.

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

No Windows, utilize:

```bat
mvnw.cmd clean test
```

## Execução das Versões RED e GREEN

Nos projetos de demonstração, as versões RED e GREEN estão separadas para facilitar a apresentação:

- **RED:** contém uma falha proposital e deve apresentar testes falhando.
- **GREEN:** contém a implementação corrigida e deve apresentar os testes aprovados.

Execute as classes RED e GREEN separadamente. A falha da versão RED é esperada e faz parte da demonstração do ciclo TDD.

## Cobertura de Código

O projeto `P1-atdd-preprojeto` utiliza JaCoCo para gerar um relatório de cobertura:

```bash
mvnw.cmd clean test jacoco:report
```

Depois da execução, o relatório HTML fica disponível em:

```text
target/site/jacoco/index.html
```

## Objetivo

Este repositório tem como objetivo registrar práticas de testes de software em Java, demonstrando como regras de negócio podem ser especificadas, implementadas e validadas por meio de testes unitários, testes de integração, BDD, ATDD e TDD.

## Autoria

Desenvolvido como parte dos estudos de testes e qualidade de software.
