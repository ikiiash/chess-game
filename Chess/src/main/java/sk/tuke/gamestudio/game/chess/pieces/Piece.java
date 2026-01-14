package sk.tuke.gamestudio.game.chess.pieces;

import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;

import java.util.HashSet;
import java.util.Set;

public abstract class Piece {
    private Coordinates coordinates;
    private final Color pieceColor;
    private final String name;

    public Piece(Coordinates coordinates, Color pieceColor, String name) {
        this.coordinates = coordinates;
        this.pieceColor = pieceColor;
        this.name = name;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public Color getPieceColor() {
        return pieceColor;
    }

    public String getName() {
        return name;
    }

    public Set<Coordinates> calculateAllAvailableCoordinates(Board board) {
        Set<Coordinates> availableCoordinates = new HashSet<>();

        for (Coordinates temp : this.calculateAllExistingCoordinates()) {
            if (temp.isValid() && canMove(board, temp)) {
                availableCoordinates.add(temp);
            }
        }

        return availableCoordinates;
    }

    protected boolean canMove(Board board, Coordinates coordinates) {
        Piece piece = board.getBoard()[coordinates.getY()][coordinates.getX()].getPiece();

        return piece == null || piece.getPieceColor() != this.getPieceColor();
    }

    protected abstract Set<Coordinates> calculateAllExistingCoordinates();

    protected Set<Coordinates> getCoordinatesBetween(Coordinates first, Coordinates second) {
        Set<Coordinates> coordinatesBetween = new HashSet<>();

        int shiftY;
        int shiftX;

        if (first.getX() == second.getX()) {
            shiftY = first.getY() < second.getY() ? 1 : -1;
            shiftX = 0;
        } else if (first.getY() == second.getY()) {
            shiftY = 0;
            shiftX = first.getX() < second.getX() ? 1 : -1;
        } else {
            shiftY = first.getY() < second.getY() ? 1 : -1;
            shiftX = first.getX() < second.getX() ? 1 : -1;
        }
        for (
                int tempY = first.getY() + shiftY, tempX = first.getX() + shiftX;

                (tempY != second.getY() || shiftY == 0) && (tempX != second.getX() || shiftX == 0);

                tempY += shiftY, tempX += shiftX

        ) {
            coordinatesBetween.add(new Coordinates(tempY, tempX));
        }
        return coordinatesBetween;
    }

    protected boolean isPieceBetween(Board board, Set<Coordinates> coordinatesBetween) {
        for (Coordinates temp : coordinatesBetween) {
            if (board.getBoard()[temp.getY()][temp.getX()].getPiece() != null) return true;
        }

        return false;
    }

    public Set<Coordinates> getAttackedTiles(Board board) {
        return this.calculateAllExistingCoordinates();
    }

    public boolean isJustEnemyKingBetween(Board board, Coordinates coordinates) {
        Set<Coordinates> coordinatesBetween = getCoordinatesBetween(this.getCoordinates(), coordinates);
        boolean isKingBetween = false;
        boolean isAnotherPieceBetween = false;

        for (Coordinates temp : coordinatesBetween) {
            Piece piece = board.getBoard()[temp.getY()][temp.getX()].getPiece();
            if (piece instanceof King && piece.getPieceColor() == this.getPieceColor().opposite()) {
                isKingBetween = true;
            } else if (board.getBoard()[temp.getY()][temp.getX()].getPiece() != null) {
                isAnotherPieceBetween = true;
            }
        }

        return isKingBetween && !isAnotherPieceBetween;
    }
}
