# Prova 1 (Prática) ATDD — Modelagem e Construção de Software

## Ambiente
- JDK 21
- Spring Boot
- Maven (atalhos `mvnw`/`mvnw.cmd` incluídos; requer Maven disponível no ambiente)
- JUnit 5
- JaCoCo

## Estrutura permitida para a solução
A modelagem e a implementação da funcionalidade escolhida devem utilizar apenas as camadas:

- `domain`
- `service`

Não é necessário desenvolver Controller, API REST, Repository, banco de dados ou interface gráfica.

## Fluxo esperado
**User Story → Critérios de Aceitação → BDD → Testes JUnit → RED → GREEN + JaCoCo → BLUE + JaCoCo**

## Execução no Windows
```bat
mvnw.cmd clean test
mvnw.cmd clean test jacoco:report
```

## Execução no Linux/macOS
```bash
./mvnw clean test
./mvnw clean test jacoco:report
```

O relatório HTML do JaCoCo será gerado em:

`target/site/jacoco/index.html`

## Atenção ao RED
Para a evidência RED, o projeto deve compilar e o teste deve ser executado. A falha deve ocorrer porque o comportamento esperado ainda não foi implementado. Erros de compilação, configuração ou inicialização não caracterizam, isoladamente, a etapa RED.

Consulte e preencha o arquivo `EVIDENCIAS.md` durante a prova.
