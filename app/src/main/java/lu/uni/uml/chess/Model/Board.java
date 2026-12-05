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
            cells[col][1] = new Pawn(PieceColor.BLACK);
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
        cells[3][7] = new Queen(PieceColor.BLACK);

        // white queen
        cells[3][0] = new Queen(PieceColor.WHITE);

        // black king
        cells[5][7] = new King(PieceColor.BLACK);

        // white king
        cells[5][0] = new King(PieceColor.WHITE);
    }

    public void playMove(Move move) {
        return;
    }

    public void endTurn() {
        return;
    }

    public GameState getGameState() {
        return gameState;
    }

    private boolean isMoveLegal(Move move) {
        return false;
    }

    private void applyMove(Move move) {
        return;
    }

    private void processGameState() {
        return;
    }

    private Piece getPieceAt(Point coordinates) {
        return new Pawn(PieceColor.WHITE);
    }

    private PieceColor getPieceColorAt(Point coordinates) {
        return PieceColor.WHITE;
    }

    private boolean canPlayerCastle() {
        return false;
    }
}
