package lu.uni.uml.chess.View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Point;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import lu.uni.uml.chess.Model.BoardController;
import lu.uni.uml.chess.Model.Move;
import lu.uni.uml.chess.Model.PieceColor;
import lu.uni.uml.chess.Model.Pieces.Bishop;
import lu.uni.uml.chess.Model.Pieces.King;
import lu.uni.uml.chess.Model.Pieces.Knight;
import lu.uni.uml.chess.Model.Pieces.Pawn;
import lu.uni.uml.chess.Model.Pieces.Piece;
import lu.uni.uml.chess.Model.Pieces.Queen;
import lu.uni.uml.chess.Model.Pieces.Rook;

/**
 * @author lucaarinaldii
 * @author jacopostocchi
 */


public class ChessWindow extends JFrame {

    private int SIZE = 8;

    private BoardController controller;
    private JButton[][] buttons = new JButton[SIZE][SIZE]; // [col][row]
    private JLabel statusLabel = new JLabel(); //bottom print label
    private Point selected = null; //first click

        public ChessWindow(BoardController controller) {
        this.controller = controller;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(SIZE, SIZE));
        for (int row = 0; row < SIZE; row++) { // 0,0 top left WHITE
            for (int col = 0; col < SIZE; col++) {
                JButton button = new JButton();
                button.setFont(new Font("ComicSans", Font.PLAIN, 36));
                button.setOpaque(true);
                button.setBorderPainted(false);
                button.setFocusPainted(false);

                Point square = new Point(col, row);
                button.addActionListener(e -> onSquareClicked(square)); //click the button save coordinates

                buttons[col][row] = button;
                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        refresh();
        setSize(760, 800); //buttons to not scale, if smaller simbols get scrambled
        setLocationRelativeTo(null);
    }


    private void onSquareClicked(Point square) {
        if (selected == null) { //first button
            if (controller.getPieceAt(square) != null) { //i add getPieceAt otherwise idk what am i moving
                selected = square;
            }
        } 
        else { //second button
            // by jacopostocchi with assistance of Claude (rejected move message)
            String error = null; // new
            try { // new
                controller.makeMove(new Move(selected, square));
            } catch (IllegalArgumentException e) { // new
                error = e.getMessage(); // new
            } // new
            selected = null;
            refresh(); // new
            if (error != null) { // new
                // shown after refresh(), otherwise refresh() would overwrite it
                statusLabel.setText("State: " + controller.getGameState() + " - " + error); // new
            } // new
            return; // new
        }
        refresh();
    }


    private void refresh() {
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                JButton button = buttons[col][row];
                button.setText(getSymbol(controller.getPieceAt(new Point(col, row))));

                if (selected != null && selected.x == col && selected.y == row) { //if i am on it is yellow
                    button.setBackground(Color.YELLOW);
                } else if ((col + row) % 2 == 0) { //chessBoard
                    button.setBackground(new Color(181, 136, 99)); // black square
                } else {
                    button.setBackground(new Color(240, 217, 181)); // white square
                }
            }
        }
        statusLabel.setText("State: " + controller.getGameState());
    }

    private String getSymbol(Piece piece) {
        if (piece == null) {
            return "";
        }
        boolean isWhite=false; 
        if( piece.getPieceColor()==PieceColor.WHITE){
            isWhite=true;
        }

        if (piece instanceof King) {
            if (isWhite==true) {
                return "♔";
            } else {
                return "♚";
            }
        }
        if (piece instanceof Queen) {
            if (isWhite==true) {
                return "♕";
            } else {
                return "♛";
            }
        }
        if (piece instanceof Rook) {
            if (isWhite==true) {
                return "♖";
            } else {
                return "♜";
            }
        }
        if (piece instanceof Bishop) {
            if (isWhite==true) {
                return "♗";
            } else {
                return "♝";
            }
        }
        if (piece instanceof Knight) {
            if (isWhite==true) {
                return "♘";
            } else {
                return "♞";
            }
        }
        if (piece instanceof Pawn) {
            if (isWhite==true) {
                return "♙";
            } else {
                return "♟";
            }
        }
        return ""; 
    }



}
