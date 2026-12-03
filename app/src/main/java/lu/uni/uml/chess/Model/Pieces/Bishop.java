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
public class Bishop extends Piece {
    // by degot-matthieu with assistance of Mistral Small 4
    private static final Set<AbsMove> ABS_MOVES =
            Set.copyOf(
                    new HashSet<AbsMove>() {
                        {
                            add(new AbsMove(1, 1)); // Diagonal up-right
                            add(new AbsMove(1, -1)); // Diagonal down-right
                            add(new AbsMove(-1, 1)); // Diagonal up-left
                            add(new AbsMove(-1, -1)); // Diagonal down-left
                        }
                    });

    public Bishop(PieceColor color) {
        super(color);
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
