package sk.tuke.gamestudio.game.chess.core;

import sk.tuke.gamestudio.game.chess.pieces.Piece;

public class Tile {
    private final Coordinates coordinates;
    private Piece piece;

    public Tile(Coordinates coordinates, Piece piece) {
        this.coordinates = coordinates;
        this.piece = piece;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }
}
