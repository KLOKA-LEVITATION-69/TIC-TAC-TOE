import java.util.Random;

public class TicTacToe {
    public static void main(String[] args) {

        char player1Symbol, player2Symbol, currentPlayer;
        Random rand = new Random();

        int toss = rand.nextInt(2);

        if (toss == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = player1Symbol;
            System.out.println("Player 1 starts!");
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = player2Symbol;
            System.out.println("Player 2 starts!");
        }

        System.out.println("Player 1 symbol: " + player1Symbol);
        System.out.println("Player 2 symbol: " + player2Symbol);
        System.out.println("Current Player: " + currentPlayer);
    }
}