/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model.Pieces;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import lu.uni.uml.chess.Model.AbsMove;
import lu.uni.uml.chess.Model.PieceColor;

/**
 * @author degot-matthieu
 */
public class Pawn extends Piece {
    // by degot-matthieu with assistance of Mistral Small 4
    private static final Map<PieceColor, Set<AbsMove>> BASE_MOVES_BY_COLOR =
            Map.of(
                    PieceColor.WHITE,
                            Set.copyOf(
                                    new HashSet<AbsMove>() {
                                        {
                                            add(new AbsMove(0, 1)); // Single step forward
                                            add(new AbsMove(1, 1)); // Capture diagonally right
                                            add(new AbsMove(-1, 1)); // Capture diagonally left
                                        }
                                    }),
                    PieceColor.BLACK,
                            Set.copyOf(
                                    new HashSet<AbsMove>() {
                                        {
                                            add(new AbsMove(0, -1)); // Single step backward
                                            add(new AbsMove(1, -1)); // Capture diagonally right
                                            add(new AbsMove(-1, -1)); // Capture diagonally left
                                        }
                                    }));
    private boolean hasMoved = false;

    public Pawn(PieceColor color) {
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

    // by degot-matthieu with assistance of Mistral Small 4
    @Override
    public Set<AbsMove> getAbsMoves() {
        if (!hasMoved) {
            // Only add double step if pawn hasn't moved yet
            Set<AbsMove> moves = new HashSet<>(BASE_MOVES_BY_COLOR.get(getPieceColor()));
            moves.add(new AbsMove(0, 2 * (getPieceColor() == PieceColor.WHITE ? 1 : -1)));
            return Set.copyOf(moves);
        }

        return BASE_MOVES_BY_COLOR.get(getPieceColor());
    }
}
