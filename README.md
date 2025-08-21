# Estudo de Grafos e Busca em Largura

Este é um projeto simples para estudo de Grafos e Pesquisa em Largura (Breadth-First Search ou BFS), baseado no livro "Entendendo Algoritmos" de Aditya Y. Bhargava.

## Sobre o Projeto

O projeto implementa um grafo onde cada nó representa uma pessoa, e as arestas representam conexões entre pessoas. O algoritmo de Busca em Largura é utilizado para encontrar um "vendedor de manga" na rede de contatos, começando por um nó inicial e explorando todos os vizinhos antes de avançar para o próximo nível de profundidade.

## Conceitos Demonstrados

### Grafos
Um grafo é uma estrutura de dados que consiste em:
- **Vértices (ou nós)**: No nosso caso, representados pela classe `Pessoa`
- **Arestas**: Conexões entre pessoas, representadas pela lista `vizinhos` em cada objeto `Pessoa`

### Busca em Largura (BFS)
A Busca em Largura é um algoritmo para percorrer ou pesquisar estruturas de dados em forma de árvore ou grafo. O algoritmo começa no nó raiz e explora todos os nós vizinhos no nível atual antes de passar para os nós do próximo nível.

Características do BFS implementado:
- Utiliza uma fila para processar os nós na ordem correta
- Mantém um conjunto de nós já visitados para evitar ciclos
- Encontra o caminho mais curto até o objetivo (neste caso, o vendedor de manga)

## Implementação

O projeto consiste em duas classes principais:
- `Pessoa`: Um registro Java que representa um nó no grafo, com nome, status de vendedor e lista de vizinhos
- `Main`: Contém a lógica principal e a implementação do algoritmo BFS no método `acharVendedorDeManga`

## Como Executar

Para executar o projeto:
1. Certifique-se de ter o JDK instalado
2. Compile os arquivos Java:
   ```
   javac src/Pessoa.java src/Main.java -d out/production/EstudandoGrafos
   ```
3. Execute a classe Main:
   ```
   java -cp out/production/EstudandoGrafos Main
   ```

## Aprendizados

Este projeto demonstra:
- Como modelar problemas do mundo real usando grafos
- Como implementar o algoritmo de Busca em Largura
- Como usar estruturas de dados como filas e conjuntos para resolver problemas de grafos
- A aplicação prática dos conceitos apresentados no livro "Entendendo Algoritmos"