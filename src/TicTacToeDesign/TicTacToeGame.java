package TicTacToeDesign;

public class TicTacToeGame implements BoardGames{

    private Board board;
    private Player playerX;
    private Player  playerO;
    private Player currentPlayer;
    private GameStateContext context;


  public TicTacToeGame(PlayerStrategy xstrategy, PlayerStrategy ostrategy, int rows, int cols){

      playerX = new Player(Symbol.X, xstrategy);
      playerO = new Player(Symbol.O, ostrategy);
      currentPlayer = playerX;
      board = new Board(rows, cols);
      context = new GameStateContext();

  }

    @Override
    public void play() {

      do{
          board.displayBoard();
          Position move = currentPlayer.checkMove(board);
          board.makeMove(move, currentPlayer.getSymbol());
          board.checkGameStatus(context, currentPlayer);
          System.out.println(context.getCurrentState());
          switchPlayer();

      }while(!context.isGameOver());
      announceResult();

    }

    public void switchPlayer(){
      if(currentPlayer == playerX) currentPlayer = playerO;
      else currentPlayer = playerX;
    }
    private void announceResult() {
        GameState state = context.getCurrentState();
        if (state instanceof XWonState) {
            System.out.println("Player X wins!");
        } else if (state instanceof OWonState) {
            System.out.println("Player O wins!");
        } else {
            System.out.println("It's a draw!");
        }
    }

}
