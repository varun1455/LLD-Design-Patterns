package TicTacToeDesign;

import java.util.Scanner;

public class HumanPlayer implements PlayerStrategy{

    private Scanner scanner;
    private String playerName;

    public HumanPlayer(String playerName){
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }
    @Override
    public Position isValidMove(Board board) {
        while(true){
            System.out.println("Enter your move " + playerName);
            try{
                int row = scanner.nextInt();
                int col = scanner.nextInt();

                Position move = new Position(row, col);
                if(board.validMove(move)){
                    return move;
                }

                System.out.println("Invalid Move try again");
            } catch (Exception e) {
                System.out.println("Invalid Input , Please enter row and cols as numbers");
                scanner.nextLine();
            }
        }

    }
}
