package TicTacToeDesign;

public class XWonState implements GameState{
    @Override
    public void next(GameStateContext gsc, Player player, boolean hasWon) {
        /// Game over
    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}
