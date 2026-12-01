/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lu.uni.uml.chess.Model;

import java.awt.Point;

/**
 * @author degot-matthieu
 */
public class Move {
    private Point from;
    private Point to;

    public Move(Point from, Point to) {
        this.from = from;
        this.to = to;
    }

    public Point getFrom() {
        return from;
    }

    public Point getTo() {
        return to;
    }

    public int getAbsX() {
        return (int) Math.abs(from.x - to.x);
    }

    public int getAbsY() {
        return (int) Math.abs(from.y - to.y);
    }

    public AbsMove toAbsMove() {
        return new AbsMove(getAbsX(), getAbsY());
    }
}
