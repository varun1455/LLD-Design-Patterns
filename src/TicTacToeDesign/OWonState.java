package TicTacToeDesign;

public class OWonState implements GameState{
    @Override
    public void next(GameStateContext gsc, Player player, boolean hasWon) {
        ///  game over
    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}
