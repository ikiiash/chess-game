package sk.tuke.gamestudio.game.chess.pieces;

import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;


import java.util.HashSet;
import java.util.Set;

public class Pawn extends Piece {
    public Pawn(Coordinates coordinates, Color pieceColor) {
        super(coordinates, pieceColor, "Pawn");
    }

    @Override
    public Set<Coordinates> calculateAllExistingCoordinates() {
        Set<Coordinates> coordinates = new HashSet<>();

        if (this.getPieceColor() == Color.WHITE) {
            coordinates.add(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX()));
            if (this.getCoordinates().getY() == 6) {
                coordinates.add(new Coordinates(this.getCoordinates().getY() - 2, this.getCoordinates().getX()));
            }
            coordinates.add(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() - 1));
            coordinates.add(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() + 1));
        } else {
            coordinates.add(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX()));
            if (this.getCoordinates().getY() == 1) {
                coordinates.add(new Coordinates(this.getCoordinates().getY() + 2, this.getCoordinates().getX()));
            }
            coordinates.add(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() - 1));
            coordinates.add(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() + 1));
        }

        return coordinates;
    }

    @Override
    public boolean canMove(Board board, Coordinates coordinates) {
        Piece piece = board.getBoard()[coordinates.getY()][coordinates.getX()].getPiece();
        if (isAttackedTile(coordinates) && piece != null && piece.getPieceColor() != this.getPieceColor()) {
            return true;
        } else if (isPieceBetween(board, getCoordinatesBetween(this.getCoordinates(), coordinates))) {
            return false;
        } else
            return !isAttackedTile(coordinates) && piece == null && !isPieceBetween(board, getCoordinatesBetween(this.getCoordinates(), coordinates));
    }

    public boolean isAttackedTile(Coordinates coordinates) {
        if (this.getPieceColor() == Color.WHITE) {
            return (coordinates.equals(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() - 1))) ||
                    (coordinates.equals(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() + 1)));
        } else {
            return (coordinates.equals(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() - 1))) ||
                    (coordinates.equals(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() + 1)));
        }
    }

    @Override
    public Set<Coordinates> getAttackedTiles(Board board) {
        Set<Coordinates> coordinates = new HashSet<>();

        for (Coordinates temp : this.calculateAllExistingCoordinates()) {
            if (this.isAttackedTile(temp)) coordinates.add(temp);
        }

        return coordinates;
    }
}
