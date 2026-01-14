package sk.tuke.gamestudio.game.chess.pieces;

import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;

import java.util.HashSet;
import java.util.Set;

public class Rook extends Piece {
    public Rook(Coordinates coordinates, Color pieceColor) {
        super(coordinates, pieceColor, "Rook");
    }

    @Override
    public Set<Coordinates> calculateAllExistingCoordinates() {
        Set<Coordinates> coordinates = new HashSet<>();

        for (int i = -7; i <= 7; i++) {
            if (i != 0) {
                coordinates.add(new Coordinates(this.getCoordinates().getY() + i, this.getCoordinates().getX()));
                coordinates.add(new Coordinates(this.getCoordinates().getY(), this.getCoordinates().getX() + i));
            }
        }

        return coordinates;
    }

    @Override
    public boolean canMove(Board board, Coordinates coordinates) {
        boolean can = super.canMove(board, coordinates);

        return can && !isPieceBetween(board, getCoordinatesBetween(this.getCoordinates(), coordinates));
    }

    @Override
    public Set<Coordinates> getAttackedTiles(Board board) {
        Set<Coordinates> coordinates = super.getAttackedTiles(board);

        coordinates.removeIf(temp -> !temp.isValid() || (this.isPieceBetween(board, getCoordinatesBetween(this.getCoordinates(), temp)) && !isJustEnemyKingBetween(board, temp)));

        return coordinates;
    }
}
