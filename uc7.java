import java.util.Random;

class TicTacToe {

    char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    Random rand = new Random();

    boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ');
    }

    void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    void computerMove() {
        int slot, row, col;

        do {
            slot = rand.nextInt(9) + 1;

            // Convert slot to row & column
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

        } while (!isValidMove(row, col)); // Loop until valid
       
        placeMove(row, col, 'O');

        System.out.println("Computer chose position: " + slot);
        displayBoard();
    }

 
    void displayBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }
    }

  
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();

        game.displayBoard();
        game.computerMove(); // UC7 execution
    }
}