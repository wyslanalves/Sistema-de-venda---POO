# 🛒 Sistema de Venda

![Java](https://img.shields.io/badge/Java-11-orange)
![Maven](https://img.shields.io/badge/Maven-build-blue)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

Sistema de vendas no console, feito em Java puro para praticar Programação Orientada a Objetos. Você informa o cliente e os produtos, e o programa calcula o total do pedido.

## Funcionalidades

- Cadastro do cliente pelo nome
- Inclusão de vários produtos no mesmo pedido, com quantidade e valor
- Cálculo do subtotal de cada produto e do total do pedido
- Valores com vírgula ou ponto (`250,00` ou `250.00`)

## Como executar

Você precisa do JDK 11 ou mais novo e do Maven.

```bash
mvn compile
java -cp target/classes br.com.sistemadevenda.Main
```

No Eclipse: botão direito em `Main.java` > **Run As > Java Application**.

## Exemplo de uso

```text
Informe o nome do cliente
Wyslan
Nome do produto: 
Geladeira
Quantidade: 
2
Valor: 
250,00
Adicionar outro produto? (S/N): 
S
Nome do produto: 
Fogão
Quantidade: 
1
Valor: 
100,50
Adicionar outro produto? (S/N): 
N
Total: R$ 600.50
```

## Estrutura

```text
src/main/java/br/com/sistemadevenda
├── Main.java          # Leitura dos dados no console
└── entity
    ├── Cliente.java   # Nome do cliente
    ├── Produto.java   # Nome, quantidade, valor e subtotal
    └── Pedido.java    # Cliente, produtos e total
```

## Conceitos praticados

- Classes, objetos e construtores
- Encapsulamento com atributos privados
- Associação entre objetos: um `Pedido` tem um `Cliente` e uma lista de `Produto`
- `BigDecimal` para cálculos com dinheiro
- Coleções com `List` e `ArrayList`

## Próximos passos

- [ ] Impedir cliente sem nome
- [ ] Tratar quantidade e valor inválidos
- [ ] Criar `ItemPedido` para separar o produto da quantidade comprada
- [ ] Controlar o estoque
- [ ] Adicionar testes com JUnit

## Autor

Feito por [Wyslan Alves](https://github.com/wyslanalves).
