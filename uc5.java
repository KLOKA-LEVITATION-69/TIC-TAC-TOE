public class TicTacToe {

    public static boolean isValidMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Out of bounds! Use values 0 to 2.");
            return false;
        }

        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'-', '-', '-'},
            {'-', 'X', '-'},
            {'-', '-', '-'}
        };

        int row = 1, col = 1;

        if (isValidMove(board, row, col)) {
            System.out.println("Move accepted");
        } else {
            System.out.println("Move rejected");
        }
    }
}