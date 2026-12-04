package lu.uni.uml.chess.Model;

import lu.uni.uml.chess.Model.Pieces.Bishop;
import lu.uni.uml.chess.Model.Pieces.King;
import lu.uni.uml.chess.Model.Pieces.Knight;
import lu.uni.uml.chess.Model.Pieces.Pawn;
import lu.uni.uml.chess.Model.Pieces.Piece;
import lu.uni.uml.chess.Model.Pieces.Queen;
import lu.uni.uml.chess.Model.Pieces.Rook;
import java.awt.Point;
import lu.uni.uml.chess.Model.Move;

/**
 * @author lucaarinaldii
 */

public class Board {

    public boolean canPlayerCastle(PieceColor color, boolean isKingSide){ //pick color and wich side is the tower, true=king, false=not king

        int y;
        if (color==PieceColor.WHITE) {
            y = 0;
        } else {
            y = 7;
        }

        int rookX;
        if (isKingSide==true) {
            rookX = 7;
        } else {
            rookX = 0;
        }

        Piece king=getPiece(new Point(4, y));
        Piece rook=getPiece(new Point(rookX, y));
        if (!(king instanceof King) || king.getPieceColor() != color || ((King) king).getHasMoved()){
            return false;
        }

        if (!(rook instanceof Rook) || rook.getPieceColor() != color || ((Rook) rook).getHasMoved()){
            return false;
        }

        if (isKingSide==true){
            for (int i = 5; i <= 6; i++){
                if (getPiece(new Point(i, y)) != null){
                    return false;
                }
            }
        } else {
            for (int i = 1; i <= 3; i++){
                if (getPiece(new Point(i, y)) != null){
                    return false;
                }
            }
        }

        return true;
    }



    public PieceColor getPieceColourAt(Point coordinates){

        Piece piece = getPiece(coordinates);
        if (piece == null){
            return null;
        }

        return piece.getPieceColor();
    }

    public Piece getPlaceAt(Point coordinates){

        return board[coordinates.x][coordinates.y];
    }

    public void setPlaceAt(Point coordinates, Piece piece){
        
        board[coordinates.x][coordinates.y] = piece;
    }   

    public void processGameState(){ //idk what is supposed to do

    }

    public void applyMove(Move move){
        Point from = move.getFrom();
        Point to = move.getTo();
        Piece piece = getPlaceAt(from);

        if (piece instanceof King && Math.abs(to.x - from.x) == 2){
            int rookFromX;
            int rookToX;
            if (to.x > from.x){
                rookFromX = 7;
                rookToX = 5;
            } 
            else{
                rookFromX = 0;
                rookToX = 3;
            }
            Piece rook = getPlaceAt(new Point(rookFromX, from.y));
            setPlaceAt(new Point(rookToX, from.y), rook);
            setPlaceAt(new Point(rookFromX, from.y), null);
            ((Rook) rook).markAsMoved();
        }

        setPlaceAt(to, piece);
        setPlaceAt(from, null);

        if (piece instanceof King) {
            ((King) piece).markAsMoved();
        } else if (piece instanceof Rook) {
            ((Rook) piece).markAsMoved();
        } else if (piece instanceof Pawn) {
            ((Pawn) piece).markAsMoved();
        }
    }

    public boolean isMoveLegal(Move move) { //is probabli divisible in smaller methods, bidhop and queen missing
        Point from = move.getFrom();
        Point to = move.getTo();

        Piece piece = getPlaceAt(from);
        if (piece == null) {
            return false;
        }

        Piece target = getPlaceAt(to);
        if (target != null && target.getPieceColor() == piece.getPieceColor()) {
            return false;
        }

        int moviment_x = to.x - from.x;
        int moviment_y = to.y - from.y;

        if (piece instanceof Pawn && moviment_y == 0) {
            if(moviment_x == 2 && !((Pawn) piece).getHasMoved()==false && getPiece(new Point(from.x+1, from.y)) == null && getPiece(new Point(from.x+2, from.y)) == null){
                return true;
                
            }
            if(moviment_x == 1 && getPiece(new Point(from.x+1, from.y)) == null){
                return true;
            }
        }

        if (piece instanceof Pawn && moviment_y == 1 && moviment_x == 1 && target.getPieceColor() != piece.getPieceColor()) {
            
            return true;
        }
        
        if (piece instanceof King && moviment_y <= 1 && moviment_x <= 1) { //ceck only normal movement in casstle case i use canPlayerCasstle

            if (target == null || target.getPieceColor() != piece.getPieceColor()) {
                return true;
            }
        }

        if (piece instanceof Knight) {
            if(moviment_x == 3 && moviment_y == 2 || moviment_x == 2 && moviment_y == 3 && target== null){
                return true;

            }
            if(target.getPieceColor() != piece.getPieceColor()){
                return true;
            }
            return false;
        }

        if (piece instanceof Bishop) {
            return false;
        }

        if (piece instanceof Rook) {
            if(moviment_y == 0){
                for(int i=from.x; i<to.x; i++){
                    if(getPiece(new Point(i, from.y)) != null){
                        return false;
                    }
                }
            }

            if(moviment_x == 0){
                for(int i=from.y; i<to.y; i++){
                    if(getPiece(new Point(from.x, i)) != null){
                        return false;
                    }

                }
            }
            return true;
        }

        if (piece instanceof Queen) {
            return false;
        }


        return true;
    }
        
}