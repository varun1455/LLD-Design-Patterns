package TicTacToeDesign;

public class OTurnsState implements GameState{
    @Override
    public void next(GameStateContext gsc, Player player, boolean hasWon) {

        if(hasWon){
            gsc.setCurrentState(player.getSymbol() == Symbol.O ? gsc.getoWonState() : gsc.getxWonState() );

        }else{
            gsc.setCurrentState(gsc.getxTurnsState());
        }
    }

    @Override
    public boolean isGameOver() {
        return false;
    }
}
