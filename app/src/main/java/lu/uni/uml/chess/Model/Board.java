/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import java.awt.Point;
import java.util.HashMap;
import lu.uni.uml.chess.Model.Pieces.Bishop;
import lu.uni.uml.chess.Model.Pieces.King;
import lu.uni.uml.chess.Model.Pieces.Knight;
import lu.uni.uml.chess.Model.Pieces.Pawn;
import lu.uni.uml.chess.Model.Pieces.Piece;
import lu.uni.uml.chess.Model.Pieces.Queen;
import lu.uni.uml.chess.Model.Pieces.Rook;

/**
 * @author degot-matthieu
 * @author lucaarinaldii
 */
public class Board {
    public static final int BOARD_SIZE = 8;

    private Piece[][] cells; // (0,0) represents the top left corner, with (col, row)
    private HashMap<BoardSnapshot, Integer> pastBoardSnapshots;
    private GameState gameState;
    private byte whiteCastleCounter, blackCastleCounter;
    private int fiftyMovesRuleCounter;

    public Board() {
        // ========= initialise attributs =========

        cells = new Piece[BOARD_SIZE][BOARD_SIZE];
        pastBoardSnapshots = new HashMap();
        gameState = GameState.WHITE_TURN;
        whiteCastleCounter = blackCastleCounter = 0;
        fiftyMovesRuleCounter = 0;

        // ========= initialise chess pieces =========

        // black pawns
        for (int col = 0; col < BOARD_SIZE; col++) {
            cells[col][6] = new Pawn(PieceColor.BLACK);
        }

        // white pawns
        for (int col = 0; col < BOARD_SIZE; col++) {
            cells[col][1] = new Pawn(PieceColor.WHITE);
        }

        // black bishops
        cells[2][7] = new Bishop(PieceColor.BLACK);
        cells[5][7] = new Bishop(PieceColor.BLACK);

        // white bishops
        cells[2][0] = new Bishop(PieceColor.WHITE);
        cells[5][0] = new Bishop(PieceColor.WHITE);

        // black knights
        cells[1][7] = new Knight(PieceColor.BLACK);
        cells[6][7] = new Knight(PieceColor.BLACK);

        // white knights
        cells[1][0] = new Knight(PieceColor.WHITE);
        cells[6][0] = new Knight(PieceColor.WHITE);

        // black rooks
        cells[0][7] = new Rook(PieceColor.BLACK);
        cells[7][7] = new Rook(PieceColor.BLACK);

        // white rooks
        cells[0][0] = new Rook(PieceColor.WHITE);
        cells[7][0] = new Rook(PieceColor.WHITE);

        // black queen
        cells[4][7] = new Queen(PieceColor.BLACK);

        // white queen
        cells[4][0] = new Queen(PieceColor.WHITE);

        // black king
        cells[3][7] = new King(PieceColor.BLACK);

        // white king
        cells[3][0] = new King(PieceColor.WHITE);

        // the starting position counts as the first occurrence for the threefold repetition
        BoardSnapshot startingSnapshot = new BoardSnapshot(cells, PieceColor.WHITE);
        pastBoardSnapshots.put(startingSnapshot, 1);
    }

    public void playMove(Move move) {
        if (move == null || isMoveLegal(move) == false) { 
            return;
        }

        if (gameState != GameState.WHITE_TURN && gameState != GameState.BLACK_TURN) {
            return;
        }

        PieceColor current;
        if (gameState == GameState.WHITE_TURN) {
            current = PieceColor.WHITE;
        }
        else{
            current = PieceColor.BLACK;
        }

        if (getPieceColorAt(move.getFrom()) != current) {
            return;
        }

        applyMove(move);
        endTurn();

        return;
    }

    public void endTurn() {
        processGameState();
    }

    public GameState getGameState() {
        return gameState;
    }

    private boolean isMoveLegal(Move move) {
        // by lucaarinaldii with assistance of Claude
        Point from = move.getFrom();
        Point to = move.getTo();

        // ========= 1. basic controls =========

        if (to.x < 0 || to.x >= BOARD_SIZE || to.y < 0 || to.y >= BOARD_SIZE) {
            return false;
        }
        Piece piece = getPieceAt(from); 
        if (piece == null) { // null if is enpty or outside the border
            return false;
        }

        PieceColor color = piece.getPieceColor();
        PieceColor enemy = PieceColor.WHITE;
        if (color == PieceColor.WHITE) {
            enemy = PieceColor.BLACK;
        }

        Piece target = getPieceAt(to);
        if (target != null && target.getPieceColor() == color) {
            return false; // can't eat your same color pieces
        }
        boolean capturesKing = target instanceof King; //check if in target there is a king

        // ========= 2. the piece can move like that? =========

        int dx = to.x - from.x;
        int dy = to.y - from.y;

        if (piece instanceof Pawn) {
            // the pawn has only one direction
            int direction = -1;
            if (color == PieceColor.WHITE) {
                direction = 1;
            }

            if (dx == 0 && dy == direction) {
                if (target != null) {
                    return false;
                }
            } else if (dx == 0 && dy == 2 * direction) {
                // allow two move only if is first move and the place is free
                Point middle = new Point(from.x, from.y + direction);
                if (((Pawn) piece).getHasMoved() || getPieceAt(middle) != null
                        || target != null) {
                    return false;
                }
            } else if (Math.abs(dx) == 1 && dy == direction) {
                // only for eat a piece
                if (target == null) {
                    return false;
                }
            } else {
                return false;
            }
        } else if (piece instanceof King && !capturesKing && move.getAbsX() == 2
                && move.getAbsY() == 0) {
            // the king moves of two only with arrocco
            if (canPlayerCastle(move)==false) {
                return false;
            }
        } else {
            AbsMove absMove = move.toAbsMove();

            if (!piece.isSliding()) {
                // sliding pieces (jumping ones)
                if (!piece.getAbsMoves().contains(absMove)) {
                    return false;
                }
            } else {
                // all the others (exept pawns)
                boolean isStraightLine = dx == 0 || dy == 0 || Math.abs(dx) == Math.abs(dy); //vertical movement, orizzontal movement, byagonal movement
                AbsMove stepMove = new AbsMove(
                        Integer.signum(absMove.getX()), Integer.signum(absMove.getY())); //-1 id negative, 0 id 0, 1 id positive
                if (!isStraightLine || !piece.getAbsMoves().contains(stepMove)) {
                    return false; //if is a random movement false
                }

                // the sqare in the way needs to be empty
                int stepX = Integer.signum(dx);
                int stepY = Integer.signum(dy);
                int x = from.x + stepX;
                int y = from.y + stepY;
                while (x != to.x || y != to.y) {
                    if (cells[x][y] != null) {
                        return false;
                    }
                    x += stepX;
                    y += stepY;
                }
            }
        }

        // ========= 3. moves that capture the king =========

        if (capturesKing) { //if a move can eat the king is check
            return true;
        }

        // ========= 4. my king doesn't have to be in check when i move =========
        // i simulate the moves

        cells[to.x][to.y] = piece; //i simulate my move
        cells[from.x][from.y] = null; //empty the from

        Point kingSquare = null;
        for (int col = 0; col < BOARD_SIZE; col++) { //i search for my king
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (cells[col][row] instanceof King
                        && cells[col][row].getPieceColor() == color) {
                    kingSquare = new Point(col, row);
                }
            }
        }

        boolean leavesKingInCheck = false;
        for (int col = 0; col < BOARD_SIZE; col++) { //i check with every opponent piece if isMoveLegal would eat my king
            for (int row = 0; row < BOARD_SIZE; row++) {
                Piece other = cells[col][row];
                if (kingSquare != null && other != null && other.getPieceColor() == enemy
                        && isMoveLegal(new Move(new Point(col, row), kingSquare))) {
                    leavesKingInCheck = true;
                }
            }
        }

        cells[from.x][from.y] = piece; //eliminate the simulation
        cells[to.x][to.y] = target;
        return !leavesKingInCheck;
    }

    private void applyMove(Move move) {
        Point from = move.getFrom();
        Point to = move.getTo();
        Piece movingPiece = cells[from.x][from.y];
        Piece capturedPiece = cells[to.x][to.y];

        if(movingPiece instanceof Pawn){
            ((Pawn) movingPiece).markAsMoved();
        }
        if(movingPiece instanceof Rook){
            ((Rook) movingPiece).markAsMoved();
        }
        if(movingPiece instanceof King){
            ((King) movingPiece).markAsMoved();
        }

        if (movingPiece instanceof King && move.getAbsX() == 2) { //the check cannot be sure wich one is possible
            int rookFromCol = 0;
            int rookToCol = to.x + 1; //short one
            if (to.x > from.x) { //long one
                rookFromCol = BOARD_SIZE - 1;
                rookToCol = to.x - 1;
            }

            Piece rook = cells[rookFromCol][from.y];
            cells[rookToCol][from.y] = rook;
            cells[rookFromCol][from.y] = null;
            ((Rook) rook).markAsMoved();



            if (movingPiece.getPieceColor() == PieceColor.WHITE) {
                whiteCastleCounter++;
            } else {
                blackCastleCounter++;
            }
        }

        cells[to.x][to.y] = movingPiece;
        cells[from.x][from.y] = null;

        if(movingPiece instanceof Pawn && (to.y == 0 || to.y == BOARD_SIZE - 1)){
            cells[to.x][to.y] = new Queen(movingPiece.getPieceColor()); //evolution in queen, idk how to put a swich in this scenario
        }

        if(capturedPiece != null || movingPiece instanceof Pawn){
            fiftyMovesRuleCounter = 0;
        } 
        else {
            fiftyMovesRuleCounter++;
        }

        return;

    }

    private void processGameState(){
        PieceColor mover = PieceColor.BLACK;
        PieceColor next = PieceColor.WHITE;
        if (gameState == GameState.WHITE_TURN) {
            mover = PieceColor.WHITE;
            next = PieceColor.BLACK;
        }

        BoardSnapshot currentSnapshot = new BoardSnapshot(cells, next);

        pastBoardSnapshots.put(currentSnapshot, pastBoardSnapshots.getOrDefault(currentSnapshot, 0) + 1);

        //king on check
        Point kingSquare = null; //next
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (cells[col][row] instanceof King && cells[col][row].getPieceColor() == next) {
                    kingSquare = new Point(col, row);
                }
            }
        }

        boolean isInCheck = false;
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (getPieceColorAt(new Point(col, row)) == mover && isMoveLegal(new Move(new Point(col, row), kingSquare))) {
                    isInCheck = true;
                }
            }
        }

        //has any legal move
        boolean hasLegalMove = false;
        for (int col = 0; col < BOARD_SIZE && hasLegalMove==false; col++) {
            for (int row = 0; row < BOARD_SIZE && hasLegalMove==false; row++) {
                if (getPieceColorAt(new Point(col, row)) != next) {
                    continue;
                }
                for (int toCol = 0; toCol < BOARD_SIZE && hasLegalMove==false; toCol++) {
                    for (int toRow = 0; toRow < BOARD_SIZE && hasLegalMove==false; toRow++) {
                        Move move = new Move(new Point(col, row), new Point(toCol, toRow));
                        hasLegalMove = isMoveLegal(move);
                    }
                }
            }
        }

        //insufficent material
        boolean isInsufficientMaterial = true;
        int nBishopMover=0;
        int nBishopNext=0;
        int nKnigthMover=0;
        int nKnigthNext=0;


        for (int col = 0; col < BOARD_SIZE && isInsufficientMaterial==true; col++) {
            for (int row = 0; row < BOARD_SIZE && isInsufficientMaterial==true; row++) {
                Piece piece = cells[col][row];

                if (piece == null) {
                    continue;
                }
                if (piece instanceof Pawn || piece instanceof Rook || piece instanceof Queen){
                    isInsufficientMaterial = false;
                    break;
                }

                if(piece instanceof Bishop){
                    if(piece.getPieceColor() == mover){
                        nBishopMover++;
                    }
                    else{
                        nBishopNext++;
                    }
                }

                if(piece instanceof Knight){
                    if(piece.getPieceColor() == mover){
                        nKnigthMover++;
                    }
                    else{
                        nKnigthNext++;
                    }
                }

                if(nBishopMover >= 2 || nBishopNext >= 2 || nKnigthMover >= 2 || nKnigthNext >= 2){ //need at least 2 bishop ot 2 horses
                    isInsufficientMaterial = false;
                    break;
                }

                if(nBishopMover ==1 && nKnigthMover == 1 || nBishopNext == 1 && nKnigthNext == 1){ //or 1 bishop and 1 horse
                    isInsufficientMaterial = false;
                    break;

                }
            }
        }


        //next state
        if (!hasLegalMove && isInCheck) { //if else otherwise they overwrite each other
            if (next == PieceColor.WHITE) {
                gameState = GameState.BLACK_WIN;
            } else {
                gameState = GameState.WHITE_WIN;
            }
        } else if (!hasLegalMove) {
            gameState = GameState.STALEMATE;
        } else if (isInsufficientMaterial) {
            gameState = GameState.INSUFFICIENT_MATERIAL;
        } else if (fiftyMovesRuleCounter >= 100) {
            gameState = GameState.FIFTY_MOVES_RULE;
        } else if (pastBoardSnapshots.getOrDefault(currentSnapshot, 0) >= 3) { // same position seen 3 times
            gameState = GameState.THREEFOLD_REPETITION;
        
        } else {
            if (next == PieceColor.WHITE) {
                gameState = GameState.WHITE_TURN;
            } else {
                gameState = GameState.BLACK_TURN;
            }
        }

        return;
    }

    public Piece getPieceAt(Point coordinates) { //with graphic interface the check is not needed
        if (coordinates.x < 0 || coordinates.x >= 8 || coordinates.y < 0 || coordinates.y >= 8){
            return null;
        }
        return cells[coordinates.x][coordinates.y];
    } //public becouse the grephic interface need it to know what is what

    private PieceColor getPieceColorAt(Point coordinates) {
        Piece piece = getPieceAt(coordinates);
        if (piece == null) {
            return null;
        }
        return piece.getPieceColor();
    }

    private boolean canPlayerCastle(Move move) { //in pawn evolution if rook put hasMoved=true
        boolean canCastle = true;
        int col = move.getTo().x;
        int row;

        if(gameState == GameState.WHITE_TURN){
            row = 0;
        } else {
            row = BOARD_SIZE - 1;
        }

        Piece kingPiece = cells[3][row];
        Piece rookPiece2 = cells[0][row];
        Piece rookPiece1 = cells[7][row];

        if (kingPiece instanceof King && ((King) kingPiece).getHasMoved() == false) {
            if (col == 5) {
                if (rookPiece1 instanceof Rook && ((Rook) rookPiece1).getHasMoved() == false) {
                    for (int i = 4; i < 7; i++) {
                        if (cells[i][row] != null) {
                            canCastle = false;
                        }
                    }
                }
                else {
                    canCastle = false;
                }
            }
            else {
                if (rookPiece2 instanceof Rook && ((Rook) rookPiece2).getHasMoved() == false) {
                    for (int i = 1; i < 3; i++) {
                        if (cells[i][row] != null) {
                            canCastle = false;
                        }
                    }
                }
                else {
                    canCastle = false;
                }
            }
        }
        else {
            canCastle = false;
        }

        return canCastle;

    }
}
