package sk.tuke.gamestudio.game.chess.core;

import sk.tuke.gamestudio.game.chess.pieces.*;

public class PieceFactory {
    public Piece createPiece(char code, Coordinates coordinates) {
        return switch (code) {
            case 'p' -> new Pawn(coordinates, Color.BLACK);
            case 'P' -> new Pawn(coordinates, Color.WHITE);
            case 'r' -> new Rook(coordinates, Color.BLACK);
            case 'R' -> new Rook(coordinates, Color.WHITE);
            case 'n' -> new Knight(coordinates, Color.BLACK);
            case 'N' -> new Knight(coordinates, Color.WHITE);
            case 'b' -> new Bishop(coordinates, Color.BLACK);
            case 'B' -> new Bishop(coordinates, Color.WHITE);
            case 'q' -> new Queen(coordinates, Color.BLACK);
            case 'Q' -> new Queen(coordinates, Color.WHITE);
            case 'k' -> new King(coordinates, Color.BLACK);
            case 'K' -> new King(coordinates, Color.WHITE);
            default -> null;
        };
    }
}
