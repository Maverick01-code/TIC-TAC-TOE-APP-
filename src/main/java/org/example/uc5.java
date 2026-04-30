package org.example;

public class uc5 {

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("UC5: Validate User Move\n");

        char[][] board = {
            {'X', '-', 'O'},
            {'-', 'X', '-'},
            {'-', '-', 'O'}
        };

        int row = 1;
        int col = 1;

        boolean valid = isValidMove(board, row, col);

        if (valid) {
            System.out.println("Move is valid. You can play here.");
        } else {
            System.out.println("Invalid move! Try another position.");
        }
    }
}
