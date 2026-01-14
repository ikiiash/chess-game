package sk.tuke.gamestudio.game.chess.pieces;

import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;

import java.util.HashSet;
import java.util.Set;

public class King extends Piece {
    public King(Coordinates coordinates, Color pieceColor) {
        super(coordinates, pieceColor, "King");
    }

    @Override
    public Set<Coordinates> calculateAllExistingCoordinates() {
        Set<Coordinates> coordinates = new HashSet<>();

        for (int y = -1; y <= 1; y++) {
            for (int x = -1; x <= 1; x++) {
                if (y == 0 && x == 0) {
                    continue;
                }
                coordinates.add(new Coordinates(this.getCoordinates().getY() + y, this.getCoordinates().getX() + x));
            }
        }

        return coordinates;
    }

    @Override
    protected boolean canMove(Board board, Coordinates coordinates) {
        boolean can = super.canMove(board, coordinates);

        return can && !board.isTileAttackedByColor(coordinates, this.getPieceColor().opposite());
    }
}
