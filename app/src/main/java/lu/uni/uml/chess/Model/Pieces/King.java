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
public class King extends Piece {
    // by degot-matthieu with assistance of Mistral Small 4
    private static final Set<AbsMove> ABS_MOVES =
            Set.copyOf(
                    new HashSet<AbsMove>() {
                        {
                            add(new AbsMove(1, 0)); // Right
                            add(new AbsMove(-1, 0)); // Left
                            add(new AbsMove(0, 1)); // Up
                            add(new AbsMove(0, -1)); // Down
                            add(new AbsMove(1, 1)); // Up-right diagonal
                            add(new AbsMove(1, -1)); // Down-right diagonal
                            add(new AbsMove(-1, 1)); // Up-left diagonal
                            add(new AbsMove(-1, -1)); // Down-left diagonal
                        }
                    });
    private boolean hasMoved = false;

    public King(PieceColor color) {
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
        return false;
    }

    @Override
    public Set<AbsMove> getAbsMoves() {
        return ABS_MOVES;
    }
}
