# Prática — Testes de Unidade: BDD, ATDD e TDD

## Case: Contratação de Funcionários

Uma empresa está desenvolvendo, em **Spring Boot**, um sistema para apoiar o RH.

### Regra de Negócio

- Pessoas com idade inferior a **16 anos** não podem ser contratadas.
- Pessoas com idade a partir de **16 e menores de 18 anos** podem ser contratadas somente em **tempo parcial**.
- Pessoas com idade entre **18 e 55 anos, inclusive**, podem ser contratadas em **tempo integral**.
- Pessoas com idade superior a **55 anos** não podem ser contratadas.

## Desafio

Siga o fluxo:

**Regra de Negócio → User Story → BDD → ATDD → TDD → Implementação**

### 1. User Story

**Como** __________________________  
**Quero** _________________________  
**Para** __________________________

### 2. BDD

Defina os critérios de aceitação e escreva os cenários usando:

- **Dado que...**
- **Quando...**
- **Então...**

### 3. ATDD — Casos de Teste

Antes de implementar a regra, determine os CTs necessários.

Exemplo:

| Caso | Entrada | Resultado esperado |
|---|---:|---|
| CT01 | Idade = 30 | TEMPO_INTEGRAL |

Identifique os demais CTs. Pense especialmente nas **fronteiras das regras de negócio**.

### 4. TDD

A classe `ContratacaoService` possui a operação:

`TipoContratacao avaliarContratacao(int idade)`

Resultados possíveis:

- `NAO_CONTRATAR`
- `TEMPO_PARCIAL`
- `TEMPO_INTEGRAL`

Para cada comportamento:

**RED → GREEN → REFACTOR**

1. Escreva primeiro o teste unitário JUnit.
2. Execute e observe o RED.
3. Implemente somente o necessário para chegar ao GREEN.
4. Refatore sem alterar o comportamento.
5. Repita para o próximo CT.

Use **AAA — Arrange, Act, Assert**.

### Regras da prática

Utilize **JUnit 5 e testes de unidade**.

Não utilize `@SpringBootTest`, Mock, MockMvc, Cucumber, `@ParameterizedTest` ou `@CsvSource`.

### Entrega

Complete este README com:

- User Story;
- critérios de aceitação;
- cenários BDD;
- CTs;
- breve descrição do ciclo RED → GREEN → REFACTOR;
- resposta à questão final.

**Questão final:** Qual foi o papel do BDD, do ATDD e do TDD na construção desta solução?
