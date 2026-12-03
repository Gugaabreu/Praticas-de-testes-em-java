# Gabarito — Testes de Unidade: BDD, ATDD e TDD

## Case: Contratação de Funcionários

Este projeto apresenta uma possível solução para a prática de testes de unidade.

## 1. User Story

**Como** responsável pelo setor de Recursos Humanos  
**Quero** avaliar a possibilidade e a modalidade de contratação de um candidato de acordo com sua idade  
**Para** garantir que as contratações respeitem as regras estabelecidas pela empresa.

## 2. Critérios de Aceitação

- CA01 — Candidato com menos de 16 anos não deve ser contratado.
- CA02 — Candidato com idade a partir de 16 e menor de 18 anos deve ser contratado somente em tempo parcial.
- CA03 — Candidato com idade entre 18 e 55 anos, inclusive, deve ser contratado em tempo integral.
- CA04 — Candidato com mais de 55 anos não deve ser contratado.

## 3. BDD

### Cenário 1 — Candidato menor de 16 anos
**Dado que** o candidato possui menos de 16 anos  
**Quando** sua contratação for avaliada  
**Então** o resultado deve ser `NAO_CONTRATAR`.

### Cenário 2 — Candidato entre 16 e menos de 18 anos
**Dado que** o candidato possui idade a partir de 16 e menor de 18 anos  
**Quando** sua contratação for avaliada  
**Então** o resultado deve ser `TEMPO_PARCIAL`.

### Cenário 3 — Candidato entre 18 e 55 anos
**Dado que** o candidato possui idade entre 18 e 55 anos, inclusive  
**Quando** sua contratação for avaliada  
**Então** o resultado deve ser `TEMPO_INTEGRAL`.

### Cenário 4 — Candidato acima de 55 anos
**Dado que** o candidato possui mais de 55 anos  
**Quando** sua contratação for avaliada  
**Então** o resultado deve ser `NAO_CONTRATAR`.

## 4. ATDD — Casos de Teste

Os CTs foram definidos antes da implementação. Além do CT01 apresentado no enunciado, os valores próximos às fronteiras são especialmente importantes.

| Caso | Entrada | Resultado esperado | Objetivo |
|---|---:|---|---|
| CT01 | Idade = 30 | TEMPO_INTEGRAL | Exemplo fornecido |
| CT02 | Idade = 15 | NAO_CONTRATAR | Imediatamente abaixo de 16 |
| CT03 | Idade = 16 | TEMPO_PARCIAL | Limite inferior do tempo parcial |
| CT04 | Idade = 17 | TEMPO_PARCIAL | Imediatamente abaixo de 18 |
| CT05 | Idade = 18 | TEMPO_INTEGRAL | Limite inferior do tempo integral |
| CT06 | Idade = 55 | TEMPO_INTEGRAL | Limite superior permitido |
| CT07 | Idade = 56 | NAO_CONTRATAR | Imediatamente acima de 55 |

> Observação: o teste de 30 anos é válido como exemplo de uma classe de equivalência, mas 15, 16, 17, 18, 55 e 56 são particularmente relevantes para verificar as fronteiras da regra.

## 5. TDD — RED → GREEN → REFACTOR

Uma sequência possível é:

1. Criar o teste para 15 anos e executá-lo antes da implementação — **RED**.
2. Implementar apenas o necessário para fazê-lo passar — **GREEN**.
3. Criar o teste para 16 anos — novo **RED**.
4. Evoluir a implementação até o novo **GREEN**.
5. Repetir o processo para 17, 18, 55 e 56 anos.
6. Ao final, revisar a implementação e eliminar complexidade desnecessária sem modificar o comportamento — **REFACTOR**.

Os testes foram escritos usando **AAA**:

- **Arrange:** prepara a idade;
- **Act:** executa `avaliarContratacao(idade)`;
- **Assert:** compara o resultado obtido com o esperado.

## 6. Teste de Unidade

O objeto é criado diretamente:

```java
service = new ContratacaoService();
```

Isso é intencional. A regra pode ser testada isoladamente sem inicializar o contexto do Spring Boot. Por isso não é necessário utilizar `@SpringBootTest`, Mock, MockMvc ou banco de dados.

## 7. Questão final

**Qual foi o papel do BDD, do ATDD e do TDD?**

- **BDD:** tornou explícitos os comportamentos esperados a partir da regra de negócio.
- **ATDD:** transformou os critérios de aceitação em exemplos concretos que deveriam ser satisfeitos pela solução antes de considerá-la aceita.
- **TDD:** orientou a implementação em pequenos ciclos, escrevendo primeiro o teste e depois o código necessário para fazê-lo passar.

Assim, a sequência da prática pode ser entendida como:

**Regra de Negócio → User Story → BDD → ATDD → TDD → Testes Unitários → Implementação**
