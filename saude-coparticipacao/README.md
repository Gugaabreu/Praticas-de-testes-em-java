# Pratica -- Testes de Unidade: BDD, ATDD e TDD (Cenario Complexo)

## Case 1: Processamento de Sinistros e Coparticipacao de Plano de Saude

### Contexto original (cenario completo)

Uma seguradora de saude esta modernizando seu motor de regras para calculo de reembolso e coparticipacao de consultas medicas. O sistema deve avaliar tres fatores principais: o tipo de plano do cliente (Basico, Executivo ou Premium), o tipo de rede (Credenciada ou Livre Escolha) e o limite da franquia anual acumulada. Se a consulta for na rede Credenciada, clientes Basico pagam 30% de coparticipacao, Executivo pagam 15% e Premium sao isentos (0%); porem, se o cliente de qualquer plano ja tiver ultrapassado R$ 1.000,00 em coparticipacoes no ano (franquia atingida), a coparticipacao cai para 0% pelo resto do ano. Se a consulta for em Livre Escolha (medico particular), o plano Basico nao tem direito a reembolso (pedido negado); o plano Executivo reembolsa 50% do valor da consulta, limitado a um teto maximo de R$ 300,00 por recibo; e o plano Premium reembolsa 80% do valor, com teto maximo de R$ 600,00. Adicionalmente, pedidos de reembolso para medicos particulares de fora do estado de domicilio do titular sofrem um desagio de 10% sobre o valor final calculado, exceto para o plano Premium, que possui cobertura nacional integral.

> Este cenario reune varias regras e jornadas possiveis. Para esta pratica, foi escolhido **um unico recorte**
> (uma User Story) do contexto acima, descrito a seguir. O restante das regras nao faz parte deste projeto.

### Recorte escolhido

Foi isolada apenas a jornada de **consultas na rede Credenciada**: o calculo do percentual de coparticipacao com base no tipo de plano e na verificacao se a franquia anual (R$ 1.000,00) ja foi atingida. As regras de reembolso em Livre Escolha, teto de reembolso e desagio por estado ficam fora do escopo desta pratica.

## Desafio

Siga o fluxo:

**Regra de Negocio -> User Story -> BDD -> ATDD -> TDD -> Implementacao**

### 1. User Story escolhida

**Como** cliente do plano de saude que agendou uma consulta na rede Credenciada
**Quero** saber o percentual de coparticipacao que devo pagar nessa consulta
**Para** saber de antemao quanto vou desembolsar, considerando meu plano e se ja atingi a franquia anual

### 2. BDD -- Comportamento esperado

**Criterios de aceitacao**

- O sistema deve calcular o percentual de coparticipacao com base no tipo de plano (Basico, Executivo, Premium).
- Se a franquia anual acumulada do cliente ultrapassar R$ 1.000,00, a coparticipacao deve ser 0%, independente do plano.
- Enquanto a franquia nao for ultrapassada (inclusive no valor exato de R$ 1.000,00), aplica-se o percentual normal do plano.

**Cenarios**

```gherkin
Cenario: Cliente Basico dentro da franquia anual
  Dado que o cliente possui o plano BASICO
  E sua franquia anual acumulada e de R$ 200,00
  Quando a consulta ocorre na rede Credenciada
  Entao a coparticipacao deve ser de 30%

Cenario: Cliente Executivo dentro da franquia anual
  Dado que o cliente possui o plano EXECUTIVO
  E sua franquia anual acumulada e de R$ 200,00
  Quando a consulta ocorre na rede Credenciada
  Entao a coparticipacao deve ser de 15%

Cenario: Cliente Premium e sempre isento
  Dado que o cliente possui o plano PREMIUM
  E sua franquia anual acumulada e de R$ 200,00
  Quando a consulta ocorre na rede Credenciada
  Entao a coparticipacao deve ser de 0%

Cenario: Franquia exatamente no limite ainda nao foi ultrapassada
  Dado que o cliente possui o plano BASICO
  E sua franquia anual acumulada e de exatamente R$ 1.000,00
  Quando a consulta ocorre na rede Credenciada
  Entao a coparticipacao deve permanecer em 30%

Cenario: Franquia anual ultrapassada zera a coparticipacao
  Dado que o cliente possui o plano BASICO ou EXECUTIVO
  E sua franquia anual acumulada ja ultrapassou R$ 1.000,00
  Quando a consulta ocorre na rede Credenciada
  Entao a coparticipacao deve cair para 0%, independentemente do plano
```

### 3. ATDD -- Casos de Teste

| Caso | Entrada | Resultado esperado |
|---|---|---|
| CT01 | plano = BASICO, franquiaAnualAcumulada = 200.00 | 0.30 |
| CT02 | plano = EXECUTIVO, franquiaAnualAcumulada = 200.00 | 0.15 |
| CT03 | plano = PREMIUM, franquiaAnualAcumulada = 200.00 | 0.0 |
| CT04 | plano = BASICO, franquiaAnualAcumulada = 1000.00 (limite exato, nao ultrapassado) | 0.30 |
| CT05 | plano = BASICO, franquiaAnualAcumulada = 1000.01 (ultrapassou) | 0.0 |
| CT06 | plano = EXECUTIVO, franquiaAnualAcumulada = 1500.00 (ultrapassou) | 0.0 |
| CT07 | plano = PREMIUM, franquiaAnualAcumulada = 1500.00 (ultrapassou) | 0.0 |

CT04 e CT05 cobrem a fronteira critica da regra de franquia (`> 1000.00` vs `<= 1000.00`).

### 4. TDD -- Do teste para a implementacao

A classe `CoparticipacaoService` possui a operacao:

`double calcularPercentualCoparticipacao(TipoPlano plano, double franquiaAnualAcumulada)`

Valores possiveis de `TipoPlano`: `BASICO`, `EXECUTIVO`, `PREMIUM`.

**Ciclo RED -> GREEN -> REFACTOR aplicado:**

1. **RED:** cada CT01-CT07 foi escrito primeiro como teste JUnit chamando `calcularPercentualCoparticipacao`. Como o metodo lancava `UnsupportedOperationException`, todos os testes falhavam (RED).
2. **GREEN:** implementado o menor codigo possivel para passar: um `if` que verifica `franquiaAnualAcumulada > 1000.00` (retorna `0.0`) e, caso contrario, um `switch` sobre o `TipoPlano` retornando o percentual fixo de cada plano (`BASICO -> 0.30`, `EXECUTIVO -> 0.15`, `PREMIUM -> 0.0`).
3. **REFACTOR:** o valor `1000.00` foi extraido para a constante `LIMITE_FRANQUIA_ANUAL`, deixando a regra de negocio auto-explicativa sem alterar o comportamento validado pelos testes.

Use **AAA -- Arrange, Act, Assert** (ja aplicado em todos os testes da classe `CoparticipacaoServiceTest`).

### Regras da pratica

Utilize **JUnit 5 e testes de unidade**.

Nao utilize `@SpringBootTest`, Mock, MockMvc, Cucumber, `@ParameterizedTest` ou `@CsvSource`.

Utilize **Jacoco** para verificar a cobertura dos testes e garantir GREEN e REFACTOR corretamente. Rode `mvn test` e confira o relatorio em `target/site/jacoco/index.html`: os 7 testes cobrem 100% das linhas e dos dois ramos do `if` (franquia ultrapassada / nao ultrapassada), alem dos tres ramos do `switch`.

### Entrega

**Questao final:** Qual foi o papel do BDD, do ATDD e do TDD na construcao desta solucao?

O **BDD** serviu para traduzir a regra de negocio, escrita em linguagem natural e cheia de condicionais, em cenarios claros no formato Dado/Quando/Entao, validados com o dono da regra antes de qualquer linha de codigo -- isso evitou ambiguidade sobre o que acontece exatamente quando a franquia e "ultrapassada" (maior que R$ 1.000,00, nao "maior ou igual"). O **ATDD** transformou cada cenario em casos de teste objetivos e mensuraveis (CT01 a CT07), destacando especialmente a fronteira entre R$ 1.000,00 exatos e R$ 1.000,01, que e o ponto onde bugs de "off-by-one" costumam aparecer. O **TDD**, por fim, guiou a implementacao propriamente dita: cada CT foi escrito antes do codigo (RED), a implementacao minima foi feita para faze-lo passar (GREEN) e, so depois de todos os testes verdes, o codigo foi limpo com a extracao da constante `LIMITE_FRANQUIA_ANUAL` (REFACTOR) -- garantindo que a regra de negocio ficasse correta, legivel e protegida por uma rede de testes automatizada.
