/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import lu.uni.uml.chess.Model.Pieces.Piece;

/**
 * @author jacopostocchi
 */
public class BoardSnapshot {
    private final Piece[][] board; 
    private final PieceColor sideToMove;

    public BoardSnapshot(Piece[][] state, PieceColor sideToMove) {
        // create a NEW matrix, a picture of the table after every move
        board = new Piece[Board.BOARD_SIZE][Board.BOARD_SIZE];
        for (int col = 0; col < Board.BOARD_SIZE; col++) {
            for (int row = 0; row < Board.BOARD_SIZE; row++) {
                board[col][row] = state[col][row];
            }
        }
        this.sideToMove = sideToMove; //I save whose turn it is
    }

    // two snapshots are equal if they have the same side to move and every cell 
    // holds the same kind of piece (same type and color) or is empty in both";
    @Override
    public boolean equals(Object o) {
        if (this == o) { // same object
            return true;
        }
        if (o == null || getClass() != o.getClass()) { // not a BoardSnapshot
            return false;
        }
        BoardSnapshot other = (BoardSnapshot) o;
        if(this.sideToMove != other.sideToMove){
            return false;
        }
        for (int col = 0; col < Board.BOARD_SIZE; col++) {
            for (int row = 0; row < Board.BOARD_SIZE; row++) {
                if (!samePiece(board[col][row], other.board[col][row])) {
                    return false; // one different cell is enough
                }
            }
        }
        return true;
    }

    // must be consistent with equals: equal snapshots must give the same hash,
    // otherwise the HashMap in Board would not find them
    @Override
    public int hashCode() {
        int hash = 1;
        for (int col = 0; col < Board.BOARD_SIZE; col++) {
            for (int row = 0; row < Board.BOARD_SIZE; row++) {
                // multiplying by 31 makes the position of the piece matter,
                // so the same pieces on different cells give a different hash
                hash = 31 * hash + hashPiece(board[col][row]);
            }
        }
        hash = 31 * hash + sideToMove.hashCode();
        return hash;
    }



    // ========= private helpers =========

    // compares two pieces by type and color, not by object identity
    // (e.g. two white rooks that swapped places count as the same position)
    private boolean samePiece(Piece a, Piece b) {
        if (a == null && b == null) { // both cells empty
            return true;
        }
        if (a == null || b == null) { // only one cell empty
            return false;
        }
        return a.getClass() == b.getClass() && a.getPieceColor() == b.getPieceColor();
    }

    // hash of a single cell, based on the same data used by samePiece (type and color)
    private int hashPiece(Piece p) {
        if (p == null) { // empty cell
            return 0;
        }
        return 31 * p.getClass().hashCode() + p.getPieceColor().hashCode();
    }


}