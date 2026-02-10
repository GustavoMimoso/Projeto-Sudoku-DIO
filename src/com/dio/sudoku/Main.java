package com.dio.sudoku;

/**
 * Classe Main - Ponto de entrada do programa
 * Pode receber argumentos da linha de comando no formato da DIO
 */
public class Main {
    public static void main(String[] args) {
        Sudoku game = new Sudoku();

        // Se houver argumentos, carregar puzzle
        if (args.length > 0) {
            System.out.println("📥 Carregando puzzle da DIO...");
            // Juntar todos os argumentos em uma string
            String puzzleData = String.join(" ", args);
            game.loadPuzzle(puzzleData);
        } else {
            // Carregar um puzzle de exemplo simples
            System.out.println("📥 Carregando puzzle de exemplo...");
            String examplePuzzle = 
                "0,0;5,true 0,1;3,true 0,4;7,true " +
                "1,0;6,true 1,3;1,true 1,4;9,true 1,5;5,true " +
                "2,1;9,true 2,2;8,true 2,7;6,true " +
                "3,0;8,true 3,4;6,true 3,8;3,true " +
                "4,0;4,true 4,3;8,true 4,5;3,true 4,8;1,true " +
                "5,0;7,true 5,4;2,true 5,8;6,true " +
                "6,1;6,true 6,6;2,true 6,7;8,true " +
                "7,3;4,true 7,4;1,true 7,5;9,true 7,8;5,true " +
                "8,4;8,true 8,7;7,true 8,8;9,true";
            game.loadPuzzle(examplePuzzle);
        }

        // Iniciar o jogo
        game.play();
        game.close();
    }
}
