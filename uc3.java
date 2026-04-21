import java.util.Scanner;

public class TicTacToe {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int slot = getPlayerMove();
        System.out.println("You selected slot: " + slot);
    }


    public static int getPlayerMove() {
        int slot;

        while (true) {
            System.out.print("Enter slot number (1-9): ");
            slot = sc.nextInt();

            if (slot >= 1 && slot <= 9) {
                return slot;
            } else {
                System.out.println("Invalid input! Please enter between 1 and 9.");
            }
        }
    }
}