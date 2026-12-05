


package lu.uni.uml.chess.Model;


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

        if(isMoveLegal(move)==false){
            return;
        }

        GameState gameState = board.getGameState();
        boolean isGameOver = true;

        switch (gameState) {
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

        if (isGameOver){
            board = new Board();
        }
    }



}