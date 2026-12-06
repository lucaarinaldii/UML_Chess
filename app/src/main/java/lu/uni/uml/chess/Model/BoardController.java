


package lu.uni.uml.chess.Model;

import java.awt.Point;
import lu.uni.uml.chess.Model.Pieces.Piece;


/**
* @author lucaarinaldii
*/

public class BoardController{
    private Board board;

    public BoardController(){
        board = new Board();
    }

    public void makeMove(Move move){
        board.playMove(move);


        GameState gameState = board.getGameState();
        boolean isGameOver = true;

        switch (gameState) { //useless now, usable if we put a message
            case WHITE_TURN:
                isGameOver = false;
                break;
            case BLACK_TURN:
                isGameOver = false;
                break;
            case WHITE_WIN:
                System.out.println("WHITE WON");
                break;
            case BLACK_WIN:
                System.out.println("BLACK WON");
                break;
            case STALEMATE:
                System.out.println("STEILMATE");
                break;
            case INSUFFICIENT_MATERIAL:
                System.out.println("INFUDDICENT MATERIALS, STAILMATE");
                break;
            case FIFTY_MOVES_RULE:
                System.out.println("50 MOVE RULE, STALEMATE");
                break;
            case THREEFOLD_REPETITION:
                System.out.println("THREEFOLD REPETITION, STALEMATE");
                break;
            default:
                break;
        }

        if (isGameOver==true){ //want a new board? close and open again
            //board = new Board();
            System.out.println("want a new board? close and open again");
        }
    }


    public Piece getPieceAt(Point coordinates) { //need it for graphic interface
        return board.getPieceAt(coordinates);
    }

    public GameState getGameState() { //in class diagram is not his class but is sipler to make the call in graphic interface
        return board.getGameState();
    }



}