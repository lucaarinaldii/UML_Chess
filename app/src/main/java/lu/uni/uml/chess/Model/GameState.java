/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package lu.uni.uml.chess.Model;

/**
 * @author degot-matthieu
 */
public enum GameState {
    WHITE_TURN,
    BLACK_TURN,
    WHITE_WIN,
    BLACK_WIN,
    STALEMATE,
    INSUFFICIENT_MATERIAL,
    FIFTY_MOVES_RULE,
    THREEFOLD_REPETITION
}
