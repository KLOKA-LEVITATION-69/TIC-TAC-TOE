import java.util.Random;
import java.util.Scanner;

class TicTacToe {

    char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    Random rand = new Random();
    Scanner sc = new Scanner(System.in);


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
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;
        } while (!isValidMove(row, col));

        placeMove(row, col, 'O');
        System.out.println("Computer chose: " + slot);
    }


    void playerMove() {
        int slot, row, col;

        do {
            System.out.print("Enter position (1-9): ");
            slot = sc.nextInt();

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

        } while (!isValidMove(row, col));

        placeMove(row, col, 'X');
    }

    // Display Board
    void displayBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }
    }

    boolean checkWin(char sym) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == sym && board[i][1] == sym && board[i][2] == sym) return true;
            if (board[0][i] == sym && board[1][i] == sym && board[2][i] == sym) return true;
        }
        if (board[0][0] == sym && board[1][1] == sym && board[2][2] == sym) return true;
        if (board[0][2] == sym && board[1][1] == sym && board[2][0] == sym) return true;

        return false;
    }

    boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }

    void startGame() {
        boolean gameOver = false;

        while (!gameOver) {

 
            displayBoard();
            playerMove();

            if (checkWin('X')) {
                displayBoard();
                System.out.println("Player Wins!");
                gameOver = true;
                break;
            }

            if (isDraw()) {
                displayBoard();
                System.out.println("It's a Draw!");
                break;
            }


            computerMove();

            if (checkWin('O')) {
                displayBoard();
                System.out.println("Computer Wins!");
                gameOver = true;
                break;
            }

            if (isDraw()) {
                displayBoard();
                System.out.println("It's a Draw!");
                break;
            }
        }
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.startGame(); // UC8 execution
    }
}