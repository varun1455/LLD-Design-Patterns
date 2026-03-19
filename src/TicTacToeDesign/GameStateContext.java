package TicTacToeDesign;

public class GameStateContext {
    private GameState  currentState;


    private GameState xTurnsState;
    private GameState oTurnsState;
    private GameState xWonState;
    private GameState oWonState;

    public GameStateContext(){

        this.xTurnsState = new XTurnsState();
        this.oTurnsState = new OTurnsState();
        this.xWonState = new XWonState();
        this.oWonState = new OWonState();
        currentState = xTurnsState;

    }

    public GameState getxTurnsState() {
        return xTurnsState;
    }

    public GameState getoTurnsState() {
        return oTurnsState;
    }

    public GameState getxWonState() {
        return xWonState;
    }

    public GameState getoWonState() {
        return oWonState;
    }

    public GameState getCurrentState(){
        return currentState;
    }
    public void setCurrentState(GameState state){
        this.currentState = state;
    }

    public void next( Player player, boolean hasWon){
            currentState.next(this, player, hasWon);
    }
    public boolean isGameOver(){
        return currentState.isGameOver();
    }
}
