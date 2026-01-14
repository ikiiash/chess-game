package sk.tuke.gamestudio.game.chess.pieces;

import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;

import java.util.HashSet;
import java.util.Set;

public class Knight extends Piece {
    public Knight(Coordinates coordinates, Color pieceColor) {
        super(coordinates, pieceColor, "Knight");
    }

    @Override
    public Set<Coordinates> calculateAllExistingCoordinates() {
        Set<Coordinates> coordinates = new HashSet<>();

        coordinates.add(new Coordinates(this.getCoordinates().getY() + 2, this.getCoordinates().getX() + 1));
        coordinates.add(new Coordinates(this.getCoordinates().getY() + 2, this.getCoordinates().getX() - 1));
        coordinates.add(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() + 2));
        coordinates.add(new Coordinates(this.getCoordinates().getY() + 1, this.getCoordinates().getX() - 2));
        coordinates.add(new Coordinates(this.getCoordinates().getY() - 2, this.getCoordinates().getX() + 1));
        coordinates.add(new Coordinates(this.getCoordinates().getY() - 2, this.getCoordinates().getX() - 1));
        coordinates.add(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() + 2));
        coordinates.add(new Coordinates(this.getCoordinates().getY() - 1, this.getCoordinates().getX() - 2));

        return coordinates;
    }
}
