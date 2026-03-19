package TicTacToeDesign;

public class Board {

    private final int rows;
    private final int cols;
    private Symbol[][] grid;

    public Board(int r, int c){
        this.rows = r;
        this.cols = c;
        grid = new Symbol[r][c];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public boolean validMove(Position p){
        return p.row >= 0 && p.row < rows && p.col >= 0 && p.col < cols && grid[p.row][p.col] == Symbol.EMPTY;
    }

    public void makeMove(Position p, Symbol s){
        if(validMove(p)) grid[p.row][p.col] = s;
    }

    public void checkGameStatus(GameStateContext context, Player currentPlayer){


        ///  check for rows
        for(int i=0; i<rows; i++){
            if(grid[i][0] != Symbol.EMPTY && winningLine(grid[i])){
                context.next(currentPlayer, true);
                return;
            }
        }

        ///  check for columns
        for(int i=0; i<cols; i++){
            Symbol[] column = new Symbol[rows];
            for(int j=0; j<rows; j++){
                column[j] = grid[j][i];
            }
            if(column[0] != Symbol.EMPTY && winningLine(column)){
                context.next(currentPlayer, true);
                return;
            }
        }

        ///  check for diagonals
        Symbol[] diagonal1 = new Symbol[rows];
        Symbol[] diagonal2 = new Symbol[cols];
        for(int i=0; i<rows; i++){
            diagonal1[i] = grid[i][i];
            diagonal2[i] = grid[i][cols-i-1];
        }
        if(diagonal1[0] != Symbol.EMPTY && winningLine(diagonal1)){
            context.next(currentPlayer, true);
            return;
        }
        if(diagonal2[0] != Symbol.EMPTY && winningLine(diagonal2)){
            context.next(currentPlayer, true);
            return;
        }

        context.next(currentPlayer, false);

    }

    public boolean winningLine(Symbol[] line){
        Symbol first = line[0];
        for(Symbol i : line){
            if(i!=first) return false;
        }
        return true;
    }

    public void displayBoard(){
        for(int i=0; i<rows; i++){

            for(int j=0; j<cols; j++){

                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
