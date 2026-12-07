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
 * @author jacopostocchi
 */
public class Board {
    public static final int BOARD_SIZE = 8;

    private Piece[][] cells; // (0,0) represents the top left corner, with (col, row)
    private HashMap<BoardSnapshot, Integer> pastBoardSnapshots;
    private GameState gameState;
    private byte whiteCastleCounter, blackCastleCounter;
    private int fiftyMovesRuleCounter;
    // by jacopostocchi with assistance of Claude (en passant)
    private Point enPassantPawn; // new: pawn that just moved two squares, otherwise null

    public Board() {
        // ========= initialise attributs =========

        cells = new Piece[BOARD_SIZE][BOARD_SIZE];
        pastBoardSnapshots = new HashMap<>(); // new
        gameState = GameState.WHITE_TURN;
        whiteCastleCounter = blackCastleCounter = 0;
        fiftyMovesRuleCounter = 0;
        enPassantPawn = null; // new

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

        // the starting position counts as the first occurrence
        // by jacopostocchi with assistance of Claude
        pastBoardSnapshots.put(new BoardSnapshot(cells), 1); // new
    }

    // rejected moves throw IllegalArgumentException (sequence diagram: B -> BC : Exception)
    // by jacopostocchi with assistance of Claude
    public void playMove(Move move) {
        if (gameState != GameState.WHITE_TURN && gameState != GameState.BLACK_TURN) {
            throw new IllegalArgumentException("The game is over"); // new
        }

        PieceColor current;
        if (gameState == GameState.WHITE_TURN) {
            current = PieceColor.WHITE;
        }
        else{
            current = PieceColor.BLACK;
        }

        if (move == null || getPieceColorAt(move.getFrom()) != current) { // new
            throw new IllegalArgumentException("It is not your piece"); // new
        } // new
        if (isMoveLegal(move) == false) { // new
            throw new IllegalArgumentException("Illegal move"); // new
        } // new

        applyMove(move);
        endTurn();
    }

    // by jacopostocchi with assistance of Claude (snapshot of the position)
    public void endTurn() {
        pastBoardSnapshots.merge(new BoardSnapshot(cells), 1, Integer::sum); // new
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
                // only for eat a piece, or en passant
                // by jacopostocchi with assistance of Claude
                Point side = new Point(to.x, from.y); // new: square beside the pawn (1, 0)
                if (target == null && !side.equals(enPassantPawn)) { // new
                    return false;
                }
            } else {
                return false;
            }
        } else if (piece instanceof King && !capturesKing && move.getAbsX() == 2
                && move.getAbsY() == 0) {
            // the king moves of two only with arrocco
            if (!canPlayerCastle()) {
                return false;
            }
            // side-specific castling checks
            // by jacopostocchi with assistance of Claude
            int rookCol = (to.x < from.x) ? 0 : BOARD_SIZE - 1; // new
            int step = Integer.signum(rookCol - from.x); // new
            Piece rook = cells[rookCol][from.y]; // new

            // 2b. the rook must be ours and never moved
            if (!(rook instanceof Rook) || rook.getPieceColor() != color // new
                    || ((Rook) rook).getHasMoved()) { // new
                return false; // new
            } // new

            // 2c. all squares between king and rook must be empty
            for (int col = from.x + step; col != rookCol; col += step) { // new
                if (cells[col][from.y] != null) { // new
                    return false; // new
                } // new
            } // new

            // 2d. the king cannot start from or pass through an attacked square
            for (int col = from.x; col != to.x; col += step) { // new
                cells[from.x][from.y] = null; // new
                Piece saved = cells[col][from.y]; // new
                cells[col][from.y] = piece; // new: king placed on the square to check
                boolean attacked = false; // new
                for (int c = 0; c < BOARD_SIZE; c++) { // new
                    for (int r = 0; r < BOARD_SIZE; r++) { // new
                        Piece other = cells[c][r]; // new
                        if (other != null && other.getPieceColor() == enemy // new
                                && isMoveLegal(new Move(new Point(c, r), // new
                                        new Point(col, from.y)))) { // new
                            attacked = true; // new
                        } // new
                    } // new
                } // new
                cells[col][from.y] = saved; // new: restore the board
                cells[from.x][from.y] = piece; // new
                if (attacked) { // new
                    return false; // new
                } // new
            } // new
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

        // en passant: the captured pawn is not on the target square, remove it too
        // by jacopostocchi with assistance of Claude
        Piece enPassantVictim = null; // new
        if (piece instanceof Pawn && dx != 0 && target == null) { // new: en passant
            enPassantVictim = cells[to.x][from.y]; // new
            cells[to.x][from.y] = null; // new
        } // new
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
        if (enPassantVictim != null) { // new: restore the captured pawn
            cells[to.x][from.y] = enPassantVictim; // new
        } // new
        return !leavesKingInCheck;
    }

    private void applyMove(Move move) {
        Point from = move.getFrom();
        Point to = move.getTo();
        Piece movingPiece = cells[from.x][from.y];
        Piece capturedPiece = cells[to.x][to.y];
        // by jacopostocchi with assistance of Claude
        boolean isPawnMove = movingPiece instanceof Pawn; // new
        // en passant: pawn moving diagonally to an empty square
        // by jacopostocchi with assistance of Claude
        if (isPawnMove && from.x != to.x && capturedPiece == null) { // new
            capturedPiece = cells[to.x][from.y]; // new: the captured pawn
            cells[to.x][from.y] = null; // new
        } // new

        // the en passant right lasts only for the opponent's next move
        if (isPawnMove && move.getAbsY() == 2) { // new
            enPassantPawn = to; // new
        } else { // new
            enPassantPawn = null; // new
        } // new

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
        // reset on capture or pawn move, otherwise count one more quiet half-move
        // by jacopostocchi with assistance of Claude
        if (capturedPiece != null || isPawnMove) { // new
            fiftyMovesRuleCounter = 0; // new
        } else {
            fiftyMovesRuleCounter++; // new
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
        } else if (pastBoardSnapshots.containsValue(3)) { // new
            // threefold repetition: by jacopostocchi with assistance of Claude
            gameState = GameState.THREEFOLD_REPETITION; // new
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

    // checks only the castling right of the player to move (king never moved);
    // the side-specific checks (rook, empty squares, attacked squares) are in isMoveLegal
    // by jacopostocchi with assistance of Claude
    private boolean canPlayerCastle() {
        int row;
        if (gameState == GameState.WHITE_TURN) {
            row = 0;
        } else {
            row = BOARD_SIZE - 1; // new
        }

        Piece king = cells[3][row]; // new: the king starts in column 3
        return king instanceof King && ((King) king).getHasMoved() == false; // new
    }
}
