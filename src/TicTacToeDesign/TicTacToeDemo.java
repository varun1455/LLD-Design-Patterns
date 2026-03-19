package TicTacToeDesign;

public class TicTacToeDemo {
    public static void main(String[] args) {
        PlayerStrategy playerXStrategy = new HumanPlayer("Player X");
        PlayerStrategy playerOStrategy = new HumanPlayer("Player O");
        TicTacToeGame game = new TicTacToeGame(playerXStrategy, playerOStrategy, 3,3);
        game.play();;
    }
}
