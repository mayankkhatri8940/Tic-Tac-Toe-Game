import java.util.Scanner;
import java.util.Random;

public class Main {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                humanMove();
            } else {
                computerMove();
            }

            printBoard();

            if (hasWon('X')) {
                System.out.println("Human wins");
                gameOver = true;
            } else if (hasWon('O')) {
                System.out.println("Computer wins");
                gameOver = true;
            } else if (isDraw()) {
                System.out.println("Draw");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn;
            }
        }
    }

    static void humanMove() {
        Scanner sc = new Scanner(System.in);
        int row, col;

        while (true) {
            row = sc.nextInt();
            col = sc.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-') {
                board[row][col] = 'X';
                break;
            }
        }
    }

    static void computerMove() {
        Random rand = new Random();

        while (true) {
            int row = rand.nextInt(3);
            int col = rand.nextInt(3);

            if (board[row][col] == '-') {
                board[row][col] = 'O';
                break;
            }
        }
    }

    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static boolean hasWon(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    static boolean isDraw() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}