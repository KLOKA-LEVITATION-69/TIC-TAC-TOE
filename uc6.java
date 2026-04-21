public class TicTacToe {

    public static void placeMove(char[][] board, int row, int col, char player) {
        board[row][col] = player;
    }

    public static void printBoard(char[][] board) {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        int row = 1, col = 1;
        char player = 'X';

        placeMove(board, row, col, player);
        printBoard(board);
    }
}
}