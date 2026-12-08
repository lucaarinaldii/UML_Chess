/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import java.util.Arrays;
import java.util.Objects;
import lu.uni.uml.chess.Model.Pieces.Piece;

/**
 * @author jacopostocchi
 */
public class BoardSnapshot {
    private final Piece[][] board;

    public BoardSnapshot(Piece[][] state) {
        board = state;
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
        return Arrays.equals(board, other.board);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(board));
    }
}
