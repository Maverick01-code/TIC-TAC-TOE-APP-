package org.example;

public class uc1 {
    public static void main(String[] args) {
        int SIZE = 3;
        char[][] board = new char[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("UC1: Tic-Tac-Toe Board Initialization\n");

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(" " + board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
