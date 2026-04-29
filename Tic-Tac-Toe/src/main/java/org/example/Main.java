public class Main {
    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };
    public static void main(String[] args) {
        int row = 1, col = 1;
        char symbol = 'X';
        if (isValidMove(row, col)) {
            placeMove(row, col, symbol);   // UC6
            System.out.println("Move placed!");
        } else {
            System.out.println("Invalid move!");
        }
        printBoard();
    }
    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}