package org.example;

import java.util.Random;

public class uc2 {

    public static void main(String[] args) {
        char player1Symbol;
        char player2Symbol;
        int currentPlayer;

        Random rand = new Random();
        int toss = rand.nextInt(2);

        System.out.println("UC2: Toss to Decide First Player and Symbol\n");

        if (toss == 0) {
            System.out.println("Player 1 wins the toss!");

            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = 1;
        } else {
            System.out.println("Player 2 wins the toss!");

            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = 2;
        }

        System.out.println("\nPlayer 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
        System.out.println("Player " + currentPlayer + " will start first.");
    }
}
