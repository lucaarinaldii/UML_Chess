


package lu.uni.uml.chess.Model;

import java.awt.Point;
import lu.uni.uml.chess.Model.Pieces.Piece;
import javax.swing.JOptionPane; // new


/**
* @author lucaarinaldii
* @author jacopostocchi
*/

public class BoardController{
    private Board board;

    public BoardController(){
        board = new Board();
    }

    // if the move is rejected, playMove throws IllegalArgumentException: it is not caught
    // here, so it propagates to the view, which tells the player
    // (sequence diagram: BC -> P "move rejected, choose another one")
    // when the game is over, the result is shown to the player
    // (sequence diagram: BC -> P "white won, game is over", ...)
    // by jacopostocchi with assistance of Claude
    public void makeMove(Move move){
        board.playMove(move);


        GameState gameState = board.getGameState();
        boolean isGameOver = true;
        String result = ""; // new

        switch (gameState) {
            case WHITE_TURN:
                isGameOver = false;
                break;
            case BLACK_TURN:
                isGameOver = false;
                break;
            case WHITE_WIN:
                System.out.println("WHITE WON");
                result = "White won, game is over"; // new
                break;
            case BLACK_WIN:
                System.out.println("BLACK WON");
                result = "Black won, game is over"; // new
                break;
            case STALEMATE:
                System.out.println("STALEMATE");
                result = "Stalemate, game is over"; // new
                break;
            case INSUFFICIENT_MATERIAL:
                System.out.println("INSUFFICIENT MATERIAL");
                result = "Insufficient material: game cannot be finished, game is over"; // new
                break;
            case FIFTY_MOVES_RULE:
                System.out.println("50 MOVE RULE");
                result = "Fifty-move rule triggered, game is over"; // new
                break;
            case THREEFOLD_REPETITION:
                System.out.println("THREEFOLD REPETITION");
                result = "Threefold repetition rule triggered, game is over"; // new
                break;
            default:
                break;
        }

        if (isGameOver==true){ //want a new board? close and open again
            //board = new Board();
            System.out.println("want a new board? close and open again");
            JOptionPane.showMessageDialog(null, // new
                    result + "\nTo play a new game, close and reopen the window."); // new
        }
    }


    public Piece getPieceAt(Point coordinates) { //need it for graphic interface
        return board.getPieceAt(coordinates);
    }

    public GameState getGameState() { //in class diagram is not his class but is sipler to make the call in graphic interface
        return board.getGameState();
    }



}