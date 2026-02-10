package com.dio.sudoku;

/**
 * Classe responsável por validar o tabuleiro Sudoku
 * Regras do Sudoku:
 * 1. Cada LINHA deve conter números 1-9 sem repetição
 * 2. Cada COLUNA deve conter números 1-9 sem repetição
 * 3. Cada QUADRANTE 3x3 deve conter números 1-9 sem repetição
 */
public class SudokuValidator {

    /**
     * Valida se um número pode ser inserido em uma posição específica
     * 
     * @param board Tabuleiro do Sudoku
     * @param row   Linha (0-8)
     * @param col   Coluna (0-8)
     * @param value Valor que queremos inserir (1-9)
     * @return true se o valor é válido naquela posição
     */
    public static boolean isValidMove(SudokuCell[][] board, int row, int col, int value) {
        // Verificar se o valor é válido (1-9)
        if (value < 1 || value > 9) {
            return false;
        }

        // Verificar linha, coluna e quadrante 3x3
        return isValidInRow(board, row, value) &&
                isValidInColumn(board, col, value) &&
                isValidInBox(board, row, col, value);
    }

    /**
     * Verifica se o valor já existe na linha
     * 
     * @return true se o valor NÃO está na linha (é válido)
     */
    private static boolean isValidInRow(SudokuCell[][] board, int row, int value) {
        for (int col = 0; col < 9; col++) {
            if (board[row][col].getValue() == value) {
                return false; // Valor já existe na linha!
            }
        }
        return true; // Valor não existe na linha, é válido
    }

    /**
     * Verifica se o valor já existe na coluna
     * 
     * @return true se o valor NÃO está na coluna (é válido)
     */
    private static boolean isValidInColumn(SudokuCell[][] board, int col, int value) {
        for (int row = 0; row < 9; row++) {
            if (board[row][col].getValue() == value) {
                return false; // Valor já existe na coluna!
            }
        }
        return true; // Valor não existe na coluna, é válido
    }

    /**
     * Verifica se o valor já existe no quadrante 3x3
     * Cada quadrante 3x3 é identificado dividindo row/col por 3
     * 
     * @return true se o valor NÃO está no quadrante (é válido)
     */
    private static boolean isValidInBox(SudokuCell[][] board, int row, int col, int value) {
        // Encontrar o canto superior esquerdo do quadrante 3x3
        // Exemplo: se row=5, startRow=3 (5/3=1, 1*3=3)
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        // Percorrer o quadrante 3x3
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j].getValue() == value) {
                    return false; // Valor já existe no quadrante!
                }
            }
        }
        return true; // Valor não existe no quadrante, é válido
    }

    /**
     * Verifica se o tabuleiro está completamente preenchido e correto
     * 
     * @return true se o Sudoku está resolvido corretamente
     */
    public static boolean isSolved(SudokuCell[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                // Se encontrar célula vazia, não está resolvido
                if (board[row][col].isEmpty()) {
                    return false;
                }
            }
        }
        // Todas as células preenchidas = resolvido!
        return true;
    }
}
