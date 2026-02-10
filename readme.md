# 🎮 Sudoku - Projeto DIO

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Completo-success?style=for-the-badge)

Projeto Sudoku desenvolvido como parte do bootcamp da **Digital Innovation One (DIO)**. Implementação completa de um jogo Sudoku em Java com interface de terminal.

## 📋 Sobre o Projeto

Este projeto implementa um jogo de Sudoku funcional com:
- ✅ Validação completa das regras do Sudoku
- ✅ Interface de terminal interativa
- ✅ Suporte ao formato de entrada da DIO
- ✅ Células fixas e editáveis
- ✅ Verificação de vitória

## 🛠️ Tecnologias Utilizadas

- **Java SE 11+**
- **Estruturas de Dados:** Arrays 2D
- **Padrões:** Orientação a Objetos, Validação de Dados

## 📂 Estrutura do Projeto

sudoku-dio/
├── src/com/dio/sudoku/
│ ├── Main.java # Ponto de entrada
│ ├── Sudoku.java # Lógica principal do jogo
│ ├── SudokuCell.java # Representação de célula
│ └── SudokuValidator.java # Validação de regras
└── README.md

text

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior instalado
- Terminal/CMD/PowerShell

### Compilação e Execução

**1. Clone o repositório:**
```bash
git clone https://github.com/SEU_USUARIO/sudoku-dio.git
cd sudoku-dio
2. Compile o projeto:

bash
javac -d bin src/com/dio/sudoku/*.java
3. Execute com puzzle de exemplo:

bash
java -cp bin com.dio.sudoku.Main
4. Execute com puzzle da DIO:

bash
java -cp bin com.dio.sudoku.Main 0,0;4,false 0,1;7,false 0,2;9,true ...
🎮 Como Jogar
O tabuleiro será exibido com números fixos (do puzzle original)

Digite os comandos no formato: linha coluna valor

Exemplo: 0 0 5 (insere 5 na posição linha 0, coluna 0)

Para limpar uma célula: linha coluna 0

Para sair: digite sair

Regras do Sudoku
Cada linha deve conter os números 1-9 sem repetição

Cada coluna deve conter os números 1-9 sem repetição

Cada quadrante 3x3 deve conter os números 1-9 sem repetição

💡 Conceitos Aplicados
✅ Programação Orientada a Objetos (POO)

Encapsulamento (classes SudokuCell, Sudoku, SudokuValidator)

Abstração de dados

Separação de responsabilidades

✅ Estruturas de Dados

Arrays 2D para representar o tabuleiro

✅ Algoritmos

Validação de linhas, colunas e quadrantes

Detecção de vitória

✅ Boas Práticas

Código limpo e legível

Comentários explicativos

Tratamento de erros

📸 Screenshot
text
┌───────┬───────┬───────┐
│ 5 3 . │ . 7 . │ . . . │
│ 6 . . │ 1 9 5 │ . . . │
│ . 9 8 │ . . . │ . 6 . │
├───────┼───────┼───────┤
│ 8 . . │ . 6 . │ . . 3 │
│ 4 . . │ 8 . 3 │ . . 1 │
│ 7 . . │ . 2 . │ . . 6 │
├───────┼───────┼───────┤
│ . 6 . │ . . . │ 2 8 . │
│ . . . │ 4 1 9 │ . . 5 │
│ . . . │ . 8 . │ . 7 9 │
└───────┴───────┴───────┘
🔗 Links Importantes
Repositório Original DIO

Draw.io para Diagramas

Regras do Sudoku

👨‍💻 Autor
Gustavo - LinkedIn | GitHub

Desenvolvido como parte do bootcamp Digital Innovation One (DIO) 🚀

📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.