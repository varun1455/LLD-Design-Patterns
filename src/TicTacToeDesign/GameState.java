package TicTacToeDesign;

public interface GameState {

    public void next(GameStateContext gsc, Player player, boolean hasWon);

    boolean isGameOver();

}
