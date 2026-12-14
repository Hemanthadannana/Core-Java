package com.ConsoleBasedApplications;

	
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    static void displayBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");

                if (j < 2) {
                    System.out.print("| ");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---------");
            }
        }
    }

    static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        char player = 'X';
        int moves = 0;

        while (moves < 9) {

            displayBoard();

            System.out.println("Player " + player + " turn");

            System.out.print("Enter row (1-3): ");
            int row = sc.nextInt() - 1;

            System.out.print("Enter column (1-3): ");
            int col = sc.nextInt() - 1;

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position!");
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println("Position already occupied!");
                continue;
            }

            board[row][col] = player;
            moves++;

            if (checkWinner(player)) {
                displayBoard();
                System.out.println("Player " + player + " Wins!");
                break;
            }

            if (moves == 9) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }

            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }

        sc.close();
    }
}



