package com.game_of_life;

public class Main {

	public static void main(String[] args) throws InterruptedException {
        GameOfLife game = new GameOfLife(25, 25);
        game.initializeGlider();
 
        int generations = 10;
 
        for (int i = 1; i <= generations; i++) {
 
            System.out.println("Generation: " + i);
            game.printBoard();
 
            game.nextGeneration();
 
            Thread.sleep(300);
            System.out.println();
        }

	}

}
