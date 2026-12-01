/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import java.util.Objects;

/**
 * @author degot-matthieu
 */
public class AbsMove {
    private final int dX;
    private final int dY;

    public AbsMove(int dX, int dY) {
        this.dX = dX;
        this.dY = dY;
    }

    public int getX() {
        return dX;
    }

    public int getY() {
        return dY;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AbsMove other = (AbsMove) o;
        return dX == other.dX && dY == other.dY;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dX, dY);
    }
}
