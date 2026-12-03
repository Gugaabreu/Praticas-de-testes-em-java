# Pratica -- Testes de Unidade: BDD, ATDD e TDD

## Case 21: Validacao de Forca de Senha (Cadastro de Usuarios)

### Contexto e Regra de Negocio

Um sistema de cadastro de usuarios precisa validar a forca de uma senha antes de permitir o cadastro. A
validacao **percorre cada caractere da senha** (laco de repeticao), contando quantos dos quatro criterios
abaixo sao atendidos:

- possui ao menos 1 letra maiuscula (A-Z);
- possui ao menos 1 letra minuscula (a-z);
- possui ao menos 1 digito numerico (0-9);
- possui ao menos 1 caractere especial (qualquer caractere que nao seja letra nem digito).

Regras de classificacao:

- Senhas com **menos de 8 caracteres** sao sempre classificadas como **"Fraca"**, independentemente de
  quantos criterios de composicao ela atenda.
- Para senhas com **8 caracteres ou mais**:
  - atender a **0 ou 1** dos quatro criterios -> **"Fraca"**;
  - atender a **exatamente 2** dos quatro criterios -> **"Media"**;
  - atender a **3 ou 4** dos quatro criterios -> **"Forte"**.

## Desafio

### 1. User Story

**Como** responsavel pelo cadastro de usuarios de um sistema
**Quero** que o sistema classifique automaticamente a forca de uma senha digitada
**Para** impedir o cadastro de senhas fracas e orientar o usuario a criar uma senha mais segura

### 2. BDD -- Comportamento esperado

**Criterios de aceitacao**

- O comprimento da senha e verificado primeiro: senhas com menos de 8 caracteres sao sempre "Fraca",
  mesmo que contenham todos os tipos de caractere.
- Para senhas com 8+ caracteres, o sistema conta quantos dos 4 criterios de composicao (maiuscula,
  minuscula, digito, especial) estao presentes, percorrendo a senha caractere a caractere.
- 0 ou 1 criterio atendido -> "Fraca"; 2 criterios -> "Media"; 3 ou 4 criterios -> "Forte".

**Cenarios**

```gherkin
Cenario: Senha curta e sempre fraca, mesmo com todos os tipos de caractere
  Dado que a senha possui menos de 8 caracteres
  E contem letra maiuscula, minuscula, digito e caractere especial
  Quando o sistema avalia a forca da senha
  Entao o resultado deve ser "Fraca"

Cenario: Senha longa com apenas um tipo de caractere
  Dado que a senha possui 8 ou mais caracteres
  E contem apenas um dos quatro criterios de composicao
  Quando o sistema avalia a forca da senha
  Entao o resultado deve ser "Fraca"

Cenario: Senha longa com exatamente dois criterios atendidos
  Dado que a senha possui 8 ou mais caracteres
  E contem exatamente dois dos quatro criterios de composicao
  Quando o sistema avalia a forca da senha
  Entao o resultado deve ser "Media"

Cenario: Senha longa com tres ou quatro criterios atendidos
  Dado que a senha possui 8 ou mais caracteres
  E contem tres ou quatro dos quatro criterios de composicao
  Quando o sistema avalia a forca da senha
  Entao o resultado deve ser "Forte"
```

### 3. ATDD -- Casos de Teste

| Caso | Entrada | Resultado esperado |
|---|---|---|
| CT01 | senha = "abc123" (6 caracteres) | FRACA |
| CT02 | senha = "Ab1!" (4 caracteres, todos os 4 criterios) | FRACA |
| CT03 | senha = "abcdefgh" (8 caracteres, so minusculas -> 1 criterio) | FRACA |
| CT04 | senha = "abcdefg1" (8 caracteres, minuscula+digito -> 2 criterios) | MEDIA |
| CT05 | senha = "Abcdefg1" (8 caracteres, maiuscula+minuscula+digito -> 3 criterios) | FORTE |
| CT06 | senha = "Abcdef1!" (8 caracteres, os 4 criterios) | FORTE |
| CT07 | senha = "ABCDEFGH" (8 caracteres, so maiusculas -> 1 criterio) | FRACA |
| CT08 | senha = "12345678" (8 caracteres, so digitos -> 1 criterio) | FRACA |
| CT09 | senha = "!@#$%^&*" (8 caracteres, so especiais -> 1 criterio) | FRACA |
| CT10 | senha = "Abcde1!" (7 caracteres, os 4 criterios) | FRACA |

CT01/CT02/CT10 cobrem a **fronteira do comprimento** (7 vs 8 caracteres, inclusive o caso em que a
composicao seria "Forte" mas o comprimento insuficiente prevalece). CT03-CT09 cobrem a **fronteira da
contagem de criterios** (1, 2, 3 e 4 criterios atendidos), incluindo cada tipo de caractere isoladamente.

### 4. TDD -- Do teste para a implementacao

A classe `PasswordService` possui a operacao:

`ForcaSenha avaliarForca(String senha)`

Resultados possiveis: `FRACA`, `MEDIA`, `FORTE`.

**Ciclo RED -> GREEN -> REFACTOR aplicado:**

1. **RED:** os 10 CTs foram escritos primeiro como testes JUnit chamando `avaliarForca`. Como o metodo
   lancava `UnsupportedOperationException`, todos falhavam (RED).
2. **GREEN:** implementado o minimo necessario:
   - um `if` inicial que retorna `FRACA` direto quando `senha.length() < 8` (constante `TAMANHO_MINIMO`);
   - um **laco `for`** percorrendo `senha.charAt(i)` para cada posicao, classificando o caractere com
     `Character.isUpperCase`, `Character.isLowerCase`, `Character.isDigit` ou, por eliminacao, como
     especial, marcando 4 flags booleanas;
   - a soma das flags define `criteriosAtendidos`, que decide entre `FORTE` (>=3), `MEDIA` (==2) ou
     `FRACA` (0 ou 1).
3. **REFACTOR:** o valor `8` foi extraido para a constante `TAMANHO_MINIMO`, deixando a regra de negocio
   auto-explicativa sem alterar o comportamento validado pelos 10 testes.

Use **AAA -- Arrange, Act, Assert** (ja aplicado em todos os testes de `PasswordServiceTest`).

### Regras da pratica

Utilize **JUnit 5 e testes de unidade**.

Nao utilize `@SpringBootTest`, Mock, MockMvc, Cucumber, `@ParameterizedTest` ou `@CsvSource`.

Utilize **Jacoco** para verificar a cobertura dos testes. Rode `mvn test` e confira o relatorio em
`target/site/jacoco/index.html`: os 10 testes cobrem 100% das linhas e todos os ramos verdadeiro/falso do
`if` de comprimento, dos quatro `if/else if` dentro do laco e das duas comparacoes finais
(`>= 3` e `== 2`).

### Entrega

**Questao final:** Qual foi o papel do BDD, do ATDD e do TDD na construcao desta solucao?

O **BDD** ajudou a esclarecer, em linguagem natural, a ordem de prioridade das regras -- em especial que o
comprimento minimo de 8 caracteres e verificado *antes* e *independentemente* da composicao da senha, o
que evita a armadilha de achar que uma senha curta mas com todos os tipos de caractere seria "Forte". O
**ATDD** transformou essa regra em casos de teste objetivos, destacando duas fronteiras distintas que
precisam ser testadas separadamente: a fronteira de **comprimento** (7 vs 8 caracteres) e a fronteira de
**contagem de criterios** (1, 2 e 3 criterios atendidos), alem de garantir que cada tipo de caractere
(maiuscula, minuscula, digito, especial) fosse testado isoladamente. O **TDD** guiou a construcao do
codigo propriamente dito: cada CT foi escrito antes da implementacao (RED), o laco de repeticao e as
flags booleanas foram implementados apenas para fazer os testes passarem (GREEN) e, com a rede de testes
verde, o "numero magico" 8 foi extraido para a constante `TAMANHO_MINIMO` (REFACTOR) -- resultando em uma
regra de composicao/contagem, que envolve iteracao sobre uma estrutura de dados (a String), corretamente
implementada e protegida por testes automatizados.
