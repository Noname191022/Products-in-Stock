# Program2

Projeto básico em Java para praticar programação orientada a objetos, entrada de dados com `Scanner` e manipulação simples de estoque.

## Sobre o projeto

O programa cadastra um produto com nome, preço e quantidade inicial em estoque. Depois permite adicionar e remover unidades, atualizando o valor total disponível em estoque.

Este projeto foi criado como exercício de aprendizado em Java, com foco em:

- criação de classes e objetos;
- uso de atributos e métodos;
- leitura de dados pelo terminal;
- organização do código em pacotes;
- cálculo de valor total em estoque.

## Estrutura

```text
src/
├── application/
│   └── Main.java
└── entities/
    └── Product.java
```

## Classe Product

A classe `Product` representa um produto e possui:

- `name`: nome do produto;
- `price`: preço unitário;
- `quantity`: quantidade em estoque.

Métodos principais:

- `totalValueInStock()`: calcula o valor total em estoque;
- `addProducts(int quantity)`: adiciona produtos ao estoque;
- `removeProducts(int quantity)`: remove produtos do estoque;
- `toString()`: retorna os dados formatados do produto.

## Como executar

Compile os arquivos Java:

```bash
javac -d out src/application/Main.java src/entities/Product.java
```

Execute o programa:

```bash
java -cp out application.Main
```

## Exemplo de uso

```text
Enter product Data:
Name: TV
Price: 900.00
Quantity: 10

Enter the number of products to be added in stock:
5

Enter the number of products to be removed from stock:
2
```

## Observação

Dependendo da configuração regional do Java, pode ser necessário digitar valores decimais com vírgula em vez de ponto, por exemplo:

```text
900,00
```

Para aceitar ponto decimal, o projeto pode usar `Locale.US` junto com o `Scanner`.
