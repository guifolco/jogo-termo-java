# 🎮 Jogo Termoo em Java (Clone do Wordle)

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=java)

## 📄 Descrição

Este projeto é uma implementação do popular jogo de adivinhação de palavras "Termoo" (conhecido mundialmente como Wordle), desenvolvido inteiramente em Java para ser executado no console. O objetivo do jogador é adivinhar uma palavra de 5 letras em 6 tentativas, recebendo dicas visuais a cada palpite.

O foco principal deste projeto foi a criação de uma **arquitetura de software limpa e organizada**, separando as responsabilidades em diferentes classes (`App` para o fluxo, `JogoTermo` para a lógica da partida e `BancoDePalavras` para gerenciar os dados). O destaque é o desenvolvimento da **lógica do algoritmo de verificação**, incluindo o tratamento correto de letras repetidas, e o gerenciamento do estado do jogo em um ambiente interativo.


## ✨ Funcionalidades

* **Banco de Palavras Externo:** O jogo carrega uma lista extensa de palavras de 5 letras a partir de um arquivo `palavras.txt`, tornando o jogo mais dinâmico e fácil de expandir.
* **Sorteio Aleatório:** Uma nova palavra secreta é sorteada a cada nova partida.
* **Lógica de Tentativas:** O jogador tem 6 chances para adivinhar a palavra.
* **Validação de Palpites:** O sistema verifica se o palpite inserido pelo usuário tem exatamente 5 letras.
* **Sistema de Dicas Inteligente (Verde/Amarelo/Cinza):**
    * **Verde (Letra Maiúscula):** Letra correta na posição correta.
    * **Amarelo (+):** Letra correta na posição errada.
    * **Cinza (-):** A letra não existe na palavra secreta.
    * O sistema utiliza um **algoritmo de duas passadas** para garantir que as dicas para letras repetidas sejam precisas.
* **Jogar Novamente:** Ao final de cada partida, o usuário tem a opção de jogar novamente.

## 🧠 Conceitos de Software Demonstrados

* **Programação Orientada a Objetos (POO):** Separação de responsabilidades em classes distintas (`App`, `JogoTermo`, `BancoDePalavras`).
* **Lógica de Algoritmos:** Implementação de um algoritmo de duas passadas (two-pass algorithm) para comparar o palpite com a palavra secreta, gerenciando o estado das letras já utilizadas.
* **Manipulação de Strings e Arrays:** Uso intensivo de métodos de `String` e arrays (`char[]`, `boolean[]`) para controlar a lógica do jogo.
* **Gerenciamento de Estado:** Controle do fluxo do jogo através de loops e variáveis de estado em uma classe que representa uma única partida.
* **Manipulação de Arquivos (I/O):** Leitura de dados de um arquivo de texto externo (`palavras.txt`) usando `FileReader` e `BufferedReader`, com tratamento de exceções (`try-catch`).

## 🛠️ Tecnologias Utilizadas

* **Java (JDK 17+)**
* **Java Collections (`ArrayList`)**
* **Git & GitHub** para controle de versão.

## 🚀 Como Executar o Projeto

1.  **Pré-requisitos:**
    * Ter o **Java (JDK 17 ou superior)** e o **Git** instalados.

2.  **Clone o Repositório:**
    ```bash
    git clone [https://github.com/guifolco/jogo-termo-java.git](https://github.com/guifolco/jogo-termo-java.git)
    ```

3.  **Navegue até a Pasta do Projeto:**
    ```bash
    cd jogo-termoo-java
    ```
    *Garanta que o arquivo `palavras.txt` está nesta pasta raiz.*

4.  **Navegue até a Pasta `src`:**
    ```bash
    cd src
    ```

5.  **Compile o Código:**
    ```bash
    javac *.java
    ```

6.  **Volte para a Pasta Raiz:**
    ```bash
    cd ..
    ```

7.  **Execute o Programa:**
    ```bash
    # É importante rodar da raiz para que o programa encontre o 'palavras.txt'
    java src/App.java
    ```
    O jogo começará imediatamente no seu terminal. Boa sorte!

## ✒️ Autor

Desenvolvido por **Guilherme Folco Lima**

[<img src="https://img.shields.io/badge/linkedin-%230077B5.svg?&style=for-the-badge&logo=linkedin&logoColor=white" />](https://www.linkedin.com/in/guilherme-folco-lima-a5a451243/)
