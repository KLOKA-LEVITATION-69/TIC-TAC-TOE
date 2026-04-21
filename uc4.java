import java.util.Scanner;

public class TicTacToe {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        int[] pos = getValidMove(board);
        System.out.println("Row: " + pos[0] + ", Column: " + pos[1]);
    }


    public static int[] getValidMove(char[][] board) {
        int slot;

        while (true) {

            System.out.print("Enter slot number (1-9): ");


            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next(); // clear invalid input
                continue;
            }

            slot = sc.nextInt();


            if (slot < 1 || slot > 9) {
                System.out.println("Enter number between 1 and 9.");
                continue;
            }

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;


            if (board[row][col] != '-') {
                System.out.println("Slot already occupied! Choose another.");
                continue;
            }

            return new int[]{row, col};
        }
    }
}