/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import java.util.Arrays;
import lu.uni.uml.chess.Model.Pieces.Piece;

/**
 * @author jacopostocchi
 */
public class BoardSnapshot {
    private final Piece[][] board;

    // by jacopostocchi with assistance of Claude
    public BoardSnapshot(Piece[][] state) {
        board = new Piece[state.length][];
        for (int col = 0; col < state.length; col++) {
            board[col] = state[col].clone();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BoardSnapshot other = (BoardSnapshot) o;
        return Arrays.deepEquals(board, other.board);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(board);
    }
}
