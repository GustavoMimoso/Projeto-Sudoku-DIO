package com.dio.sudoku;

/**
 * Representa uma célula individual do tabuleiro Sudoku
 * Cada célula tem:
 * - Um valor (número de 1 a 9, ou 0 se vazio)
 * - Um status se é editável ou não (células fixas do puzzle não podem ser alteradas)
 */
public class SudokuCell {
    private int value;        // Valor da célula (0-9, onde 0 = vazio)
    private boolean isFixed;  // Se true, célula não pode ser editada (parte do puzzle original)

    /**
     * Construtor - cria uma célula com valor e status de editável
     * @param value Valor inicial da célula
     * @param isFixed Se a célula é fixa (parte do puzzle original)
     */
    public SudokuCell(int value, boolean isFixed) {
        this.value = value;
        this.isFixed = isFixed;
    }

    // Getter para o valor
    public int getValue() {
        return value;
    }

    // Setter para o valor - só permite mudar se NÃO for célula fixa
    public void setValue(int value) {
        if (!isFixed) {
            this.value = value;
        }
    }

    // Verifica se a célula é fixa (não editável)
    public boolean isFixed() {
        return isFixed;
    }

    // Verifica se a célula está vazia
    public boolean isEmpty() {
        return value == 0;
    }

    /**
     * Retorna representação em String da célula
     * Células vazias mostram ".", células com valor mostram o número
     */
    @Override
    public String toString() {
        return isEmpty() ? "." : String.valueOf(value);
    }
}
