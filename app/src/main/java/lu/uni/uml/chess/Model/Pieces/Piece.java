/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model.Pieces;

import java.util.Set;
import lu.uni.uml.chess.Model.AbsMove;
import lu.uni.uml.chess.Model.PieceColor;

/**
 * @author degot-matthieu
 */
public abstract class Piece {
    private final PieceColor color;

    public Piece(PieceColor color) {
        this.color = color;
    }

    public PieceColor getPieceColor() {
        return color;
    }

    public abstract boolean isSliding();

    // The choice to have Piece.getAbsMoves() be abstract is because to have the
    // absolute moves be defined as final they have to be declared in each
    // subclass individually. This function allows to expose a common function
    // to access these moves. The Set should be backed by a HashSet and provide
    // an immutable set of AbsMoves.
    public abstract Set<AbsMove> getAbsMoves();
}
