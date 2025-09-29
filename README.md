# Programação II - Exercícios Capítulo 2 (Volume 3) - UFRPE EAD

**"Este projeto reúne os exercícios do Capítulo 2 (Construtores, Encapsulamento e Atributos Estáticos) do Volume 3 da apostila da disciplina de Programação II, do curso de Bacharelado em Sistemas de Informação (EAD) da UFRPE.

O material didático, escrito por Fernando Trinta, publicado pela UFRPE, explora a aplicação prática da Programação Orientada a Objetos com Java. Os exercícios foram implementados em um único projeto, com o objetivo de aplicar e fixar os conceitos estudados no capítulo, como a implementação de classes e objetos, o uso de construtores, encapsulamento e a sobrecarga de métodos."**

## Estrutura do Projeto

- `TesteProduto.java`: Para vizualizar o cadastro de produtos com informações fixa no codigo.

## Exercícios

### Exercício 01

**Descrição:** Modifique as classes Produto e Fornecedor especificadas nos exercícios do
capítulo 1 deste volume, para que cada uma delas forneça um construtor onde
sejam passados parâmetros para inicializar todos os atributos de cada classe.

**Resultado:**

![Exemplo do Exercício 01](imagens/Cap1Exercicio01.png)

---

### Exercício 02

**Descrição:** Modifique as classes Produto e Fornecedor, fazendo com que todos seus
atributos sejam privados. Crie métodos acessores para cada atributo destas classes.

**Resultado:**

![Exemplo de saída do Exercício 02](imagens/Cap1Exercicio02.png)

---

### Exercício 03

**Descrição:** De acordo com as modificações realizadas, a classe TesteProduto continua
compilando? Se não, quais são os erros apresentados. Explique cada um deles.
Altere a classe TesteProduto para que a mesma volte a funcionar, de acordo
com as mudanças realizadas nos exercícios 1 e 2 deste capítulo.

**Resultado:**

ver aqquivo exercicio03.txt

---

### Exercício 04

**Descrição:** Modifique a classe Produto, adicionando dois atributos estáticos chamados
totalProdutos e numeroProdutos.

**Resultado:**

![Exemplo de saída do Exercício 04](imagens/Cap1Exercicio04.png)

---

### Exercício 05

**Descrição:** Modifique o construtor da classe Produto, fazendo com que, a cada novo
produto, a variável estática numeroProdutos seja incrementada de um, e a
variável estática totalProdutos seja acrescida com o valor do produto criado.

**Resultado:**

![Exemplo de saída do Exercício 05](imagens/Cap1Exercicio05.png)

---

### Exercício 06

**Descrição:** Crie um método estático chamado getMediaValor, que retorna o total
acumulado dos valores dos produtos, dividido pelo número de produtos criados.

**Resultado:**

Verificar o arquivo exercicio08.txt

---

### Exercício 07

**Descrição:** Modifique a classe TesteProduto e apresente o resultado do método estático
getMediaValor em dois momentos. Antes da criação de qualquer produto, e
depois da criação dos três produtos especificados nos exercícios do capítulo 1. Obs:
Note que antes da criação de qualquer objeto, o valor de numeroProdutos será
igual a zero. Neste caso, a tentativa da divisão de um número por zero resultará em
erro. Você deve tratar esta situação.

**Resultado:**

![Exemplo de saída do Exercício 09](imagens/Cap1Exercicio09.png)

---

### Exercício 08

**Descrição:** Crie uma constante na classe Produto chamada VALOR_MAXIMO. Esta constante
deve ter o valor de 50000. Modifique a classe TesteProduto e imprima uma
mensagem no começo do programa: “O preço máximo de um produto é 50000”.
Essa mensagem deve utilizar a constante definida na classe Produto.

**Resultado:**

![Exemplo de saída do Exercício 09](imagens/Cap1Exercicio09.png)

---

## Como baixar e executar o projeto

### 1. Clonar o repositório

No terminal, execute:

```sh
git clone https://github.com/lipeqalves/java-exercicios-bsi-vol3-cap2.git
```

Depois, acesse a pasta do projeto:

```sh
cd java-exercicios-ufrpe-vol3-cap2
```

### 2. Compilar e executar o App.java

Entre na pasta `src`:

```sh
cd src
```

Compile e Execute o programa:

```sh
javac TestaProduto.java
```

```sh
java TestaProduto
```

Assim, vai ser posivel testar vizualizar o cadastro de um unico produto.

```sh
javac TestaConjuntoProdutos.java
```

```sh
java TestaConjuntoProdutos
```

dessa forma teremos o exemplos para cadastrar, excluir, atualizar e atualizar preço de varios produtos.

#### Exemplo do menu exibido

```text
===== MENU DE EXERCÍCIOS =====
1 - Cadastrar Produto
2 - Remover Produto
3 - Vizualizar Produto
4 - Atualizar Produto
5 - Atualizar Preço do Produto
0 - Sair
Escolha uma opção:
```

---

Projeto desenvolvido para fins acadêmicos - UFRPE EAD
