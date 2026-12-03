# Evidências — Prova 1 (Prática) ATDD

## 1. Funcionalidade/regra escolhida
Verificar se o aluno está apto ou não a receber cursos extras em relação a sua média ao finalizar um curso.

## 2. User Story
**Como** dono da plataforma
**Quero**  saber se, o aluno é devidamente classificado como apto para realizar ou não mais cursos
**Para**  garantir que as regras do negócio estão sendo atendidas

## 3. Critérios de Aceitação
1. CA01 - Um aluno com média maior que 7 deve receber um aviso dizendo que ele tem direito de realizar 3 cursos extras
2. CA02 - Um aluno com a média menor ou igual a 7 e maior ou igual 6 deve receber um aviso dizendo que ele tem direito de realizar um curso extra
3. CA03 - Um aluno com a média menor do que 6 deve receber um aviso dizendo que não há curso extra.

## 4. BDD — Cenários Given / When / Then
### Cenário 1
**Given / Dado que:**  Um aluno tenha a média maior que 7
**When / Quando:**  quando concluir o curso
**Then / Então:**  deve receber um aviso de que pode realizar 3 cursos extras

### Cenário 2
**Given / Dado que:**  Um aluno tenha a média menor ou igual 7 e maior ou igual 6
**When / Quando:**  quando concluir o curso
**Then / Então:**  deve receber um aviso de que pode realizar 1 curso extra

### Cenário 2
**Given / Dado que:**  Um aluno tenha a média menor que 6
**When / Quando:**  quando concluir o curso
**Then / Então:**  deve receber um aviso de que não há curso extra


## 5. Testes JUnit implementados

Está em: MediasConclusaoServiceTest

## 6. RED
**Evidência:**  

Código comentado com "RED"

print está no word do projeto

**Por que a falha representa RED:**  
A implementação do código que valida a regra de negócio está com uma lógica errada, isso faz com que alguns testes
acabem passando, enquanto outros não.

## 7. GREEN
**Evidência dos testes passando:**  

o print está no word e está implementado diretamente no código já

### JaCoCo — GREEN
**Cobertura observada e breve análise:**  

Print está no word

Breve análise: Tudo está verde, o que indica que a implementação do blue não é necessária, pois ao implementar
o green, o blue já foi implementado junto. Conseguimos notar isso pois, não há nada em amarelo no código
(sinal de que devemos refatorar), tudo está verde, ou seja, o código está implementado corretamente (green)
mas também está refatorado (blue)

## 8. BLUE — Refatoração
**O que foi refatorado:**  

A implementação do green já está refatorada, não é necessário fazer uma refatoração a mais

**Justificativa:**  
Ao analisar o relatório do jacoco, todas as linhas estão constando como verdes, e como foi explicado em sala,
quando aparece uma linha pintada em amarelo é sinal de que devemos realizar uma refatoração, pois o código
não está bom o suficiente. Outra prova de que não foi necessário refatorar são os valores do "Cxty", foi
recomendado para nós que esse valor não passe de 10, mas que a professora considera no mercado um teto de 7,
e no meu caso, esse foi o teto atingido, o que me leva a reforçar o fato de que estou dentro do esperado para
um código bom e limpo.

**Evidência de que os testes continuam passando:** 

Estão no word (blue e green)

### JaCoCo — BLUE
**Cobertura após a refatoração e comparação com o GREEN:**  

A implementação foi feita de uma só vez, o green foi implementado e constou que não havia necessidade do
blue, ou seja, o blue foi feito juntamente com o green
