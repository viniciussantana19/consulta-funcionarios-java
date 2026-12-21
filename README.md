# Consulta e Análise de Funcionários em Java

## Sobre o projeto

Projeto desenvolvido em Java com o objetivo de praticar e consolidar conhecimentos em Programação Orientada a Objetos, Collections, manipulação de arquivos e Stream API.

A aplicação realiza a leitura de dados de funcionários armazenados em um arquivo de texto (`.txt`), permitindo executar operações de filtragem, ordenação e processamento de informações utilizando recursos da linguagem Java.

O projeto demonstra como trabalhar com dados externos, armazená-los em coleções e realizar consultas utilizando a Stream API.

## Funcionalidades

- Leitura de informações de funcionários através de um arquivo `.txt`.
- Conversão dos dados importados em objetos da classe `Employee`.
- Armazenamento dos funcionários em uma coleção utilizando `ArrayList`.
- Solicitação de um valor salarial para realizar consultas.
- Filtragem de funcionários que possuem salário superior ao valor informado.
- Ordenação dos resultados em ordem alfabética pelo nome.
- Exibição dos e-mails dos funcionários encontrados.
- Identificação dos funcionários cujos nomes começam com a letra "M".
- Cálculo da soma salarial dos funcionários identificados.

## Tecnologias e conceitos utilizados

### Java e POO

- Programação Orientada a Objetos.
- Encapsulamento.
- Classes, atributos e construtores.
- Getters e Setters.
- Sobrescrita do método `toString()`.

### Collections

- Interface `List`.
- Implementação `ArrayList`.
- Armazenamento e iteração de objetos em coleções.

### Manipulação de arquivos

- `FileReader` para leitura de arquivos.
- `BufferedReader` para leitura eficiente de linhas.
- `readLine()` para percorrer os registros.
- `split()` para separar os campos de cada linha.
- Try-with-resources para gerenciamento automático de recursos.

### Tratamento de exceções

- `IOException`.
- Tratamento de erros durante a leitura do arquivo.

### Stream API

- `stream()` para processamento de coleções.
- `filter()` para filtragem de elementos.
- `sorted()` para ordenação dos resultados.
- `mapToDouble()` para conversão em um fluxo de valores primitivos.
- `sum()` para realizar operações de soma.
- `forEach()` para percorrer e apresentar os resultados.

### Expressões e interfaces funcionais

- Lambda Expressions.
- Method References.
- `Comparator`.
- Referências a métodos como `Employee::getName` e `Employee::getSalary`.

## Estrutura do projeto

```text
src
└── application
    ├── Program.java
    └── Employee.java

in.txt
