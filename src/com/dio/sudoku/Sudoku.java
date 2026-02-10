package com.dio.sudoku;

import java.util.Scanner;

/**
 * Classe principal do jogo Sudoku
 * Gerencia o tabuleiro e a interação com o usuário
 */
public class Sudoku {
    private SudokuCell[][] board; // Tabuleiro 9x9
    private Scanner scanner;

    /**
     * Construtor - inicializa o tabuleiro vazio
     */
    public Sudoku() {
        board = new SudokuCell[9][9];
        scanner = new Scanner(System.in);
        initializeEmptyBoard();
    }

    /**
     * Inicializa todas as células como vazias e editáveis
     */
    private void initializeEmptyBoard() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                board[row][col] = new SudokuCell(0, false);
            }
        }
    }

    /**
     * Carrega um puzzle inicial a partir dos argumentos da DIO
     * Formato: "linha,coluna;valor,isFixed linha,coluna;valor,isFixed ..."
     * Exemplo: "0,0;4,false 0,1;7,false"
     */
    public void loadPuzzle(String puzzleData) {
        // Resetar tabuleiro
        initializeEmptyBoard();

        // Dividir por espaços para pegar cada célula
        String[] cells = puzzleData.trim().split("\\s+");

        for (String cell : cells) {
            try {
                // Formato: "row,col;value,isFixed"
                String[] parts = cell.split(";");
                String[] position = parts[0].split(",");
                String[] valueData = parts[1].split(",");

                int row = Integer.parseInt(position[0]);
                int col = Integer.parseInt(position[1]);
                int value = Integer.parseInt(valueData[0]);
                boolean isFixed = Boolean.parseBoolean(valueData[1]);

                // Validar coordenadas
                if (row >= 0 && row < 9 && col >= 0 && col < 9) {
                    board[row][col] = new SudokuCell(value, isFixed);
                }
            } catch (Exception e) {
                System.err.println("Erro ao processar célula: " + cell);
            }
        }
    }

    /**
     * Imprime o tabuleiro no console de forma visualmente agradável
     */
    public void printBoard() {
        System.out.println("\n┌───────┬───────┬───────┐");
        for (int row = 0; row < 9; row++) {
            System.out.print("│ ");
            for (int col = 0; col < 9; col++) {
                SudokuCell cell = board[row][col];

                // Células fixas em MAIÚSCULA, editáveis em minúscula
                if (cell.isEmpty()) {
                    System.out.print(". ");
                } else if (cell.isFixed()) {
                    System.out.print(cell.getValue() + " ");
                } else {
                    System.out.print(cell.getValue() + " ");
                }

                // Separadores verticais a cada 3 colunas
                if ((col + 1) % 3 == 0) {
                    System.out.print("│ ");
                }
            }
            System.out.println();

            // Separadores horizontais a cada 3 linhas
            if ((row + 1) % 3 == 0 && row < 8) {
                System.out.println("├───────┼───────┼───────┤");
            }
        }
        System.out.println("└───────┴───────┴───────┘");
    }

    /**
     * Permite o usuário inserir um valor em uma posição
     */
    public void insertValue(int row, int col, int value) {
        // Validar coordenadas
        if (row < 0 || row >= 9 || col < 0 || col >= 9) {
            System.out.println("❌ Posição inválida! Use valores entre 0 e 8.");
            return;
        }

        // Verificar se a célula é editável
        if (board[row][col].isFixed()) {
            System.out.println("❌ Esta célula faz parte do puzzle original e não pode ser editada!");
            return;
        }

        // Validar se o valor é permitido naquela posição
        if (value == 0) {
            // Valor 0 = limpar célula
            board[row][col].setValue(0);
            System.out.println("✓ Célula limpa!");
        } else if (SudokuValidator.isValidMove(board, row, col, value)) {
            board[row][col].setValue(value);
            System.out.println("✓ Valor inserido com sucesso!");
        } else {
            System.out.println("❌ Movimento inválido! O número " + value +
                    " viola as regras do Sudoku nesta posição.");
        }
    }

    /**
     * Inicia o loop principal do jogo
     */
    public void play() {
        System.out.println("╔═══════════════════════════════════════╗");
        System.out.println("║     🎮 SUDOKU - Projeto DIO 🎮       ║");
        System.out.println("╚═══════════════════════════════════════╝");

        while (true) {
            printBoard();

            // Verificar se o puzzle foi resolvido
            if (SudokuValidator.isSolved(board)) {
                System.out.println("\n🎉 PARABÉNS! Você resolveu o Sudoku! 🎉");
                break;
            }

            System.out.println("\nComandos:");
            System.out.println("  1. Inserir número: digite 'linha coluna valor' (ex: 0 0 5)");
            System.out.println("  2. Limpar célula: digite 'linha coluna 0'");
            System.out.println("  3. Sair: digite 'sair'");
            System.out.print("\n> ");

            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("sair")) {
                System.out.println("Obrigado por jogar! 👋");
                break;
            }

            // Processar entrada
            try {
                String[] parts = input.split("\\s+");
                if (parts.length == 3) {
                    int row = Integer.parseInt(parts[0]);
                    int col = Integer.parseInt(parts[1]);
                    int value = Integer.parseInt(parts[2]);
                    insertValue(row, col, value);
                } else {
                    System.out.println("❌ Formato inválido! Use: linha coluna valor");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, digite apenas números!");
            }
        }
    }

    /**
     * Fecha o scanner quando o jogo termina
     */
    public void close() {
        scanner.close();
    }
}
