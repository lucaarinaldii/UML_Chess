/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model.Pieces;

import java.util.HashSet;
import java.util.Set;
import lu.uni.uml.chess.Model.AbsMove;
import lu.uni.uml.chess.Model.PieceColor;

/**
 * @author degot-matthieu
 */
public class Rook extends Piece {
    // by degot-matthieu with assistance of Mistral Small 4
    private static final Set<AbsMove> ABS_MOVES =
            Set.copyOf(
                    new HashSet<AbsMove>() {
                        {
                            // Horizontal and vertical moves
                            add(new AbsMove(1, 0)); // Right
                            add(new AbsMove(-1, 0)); // Left
                            add(new AbsMove(0, 1)); // Up
                            add(new AbsMove(0, -1)); // Down
                        }
                    });
    private boolean hasMoved = false;

    public Rook(PieceColor color) {
        super(color);
    }

    public void markAsMoved() {
        hasMoved = true;
    }

    public boolean getHasMoved() {
        return hasMoved;
    }

    @Override
    public boolean isSliding() {
        return true;
    }

    @Override
    public Set<AbsMove> getAbsMoves() {
        return ABS_MOVES;
    }
}
