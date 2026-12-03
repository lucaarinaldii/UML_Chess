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
public class Knight extends Piece {
    // by degot-matthieu with assistance of Mistral Small 4
    private static final Set<AbsMove> ABS_MOVES =
            Set.copyOf(
                    new HashSet<AbsMove>() {
                        {
                            add(new AbsMove(2, 1)); // Two up, one right
                            add(new AbsMove(2, -1)); // Two down, one right
                            add(new AbsMove(-2, 1)); // Two up, one left
                            add(new AbsMove(-2, -1)); // Two down, one left
                            add(new AbsMove(1, 2)); // One up, two right
                            add(new AbsMove(1, -2)); // One down, two right
                            add(new AbsMove(-1, 2)); // One up, two left
                            add(new AbsMove(-1, -2)); // One down, two left
                        }
                    });

    public Knight(PieceColor color) {
        super(color);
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
