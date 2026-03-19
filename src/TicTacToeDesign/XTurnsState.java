package TicTacToeDesign;

public class XTurnsState implements GameState{


    @Override
    public void next(GameStateContext gsc, Player player, boolean hasWon) {
        if(hasWon){
            gsc.setCurrentState(player.getSymbol() == Symbol.X? gsc.getxWonState() : gsc.getoWonState());
        }else{
            gsc.setCurrentState(gsc.getoTurnsState());
        }
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
