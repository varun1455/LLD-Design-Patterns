package TicTacToeDesign;

public class Player {
    public Symbol symbol;
    public PlayerStrategy playerStrategy;
    public Player(Symbol symbol, PlayerStrategy playerStrategy){
        this.symbol = symbol;
        this.playerStrategy = playerStrategy;
    }
    public Symbol getSymbol(){
        return symbol;
    }
    public PlayerStrategy getPlayerStrategy(){
        return playerStrategy;
    }
    public Position checkMove(Board board){
        return playerStrategy.isValidMove(board);
    }
}
