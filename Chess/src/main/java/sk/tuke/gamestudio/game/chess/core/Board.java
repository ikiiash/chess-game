package sk.tuke.gamestudio.game.chess.core;

import sk.tuke.gamestudio.game.chess.pieces.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Board {
    private Tile[][] board;
    private List<Piece> pieces = new ArrayList<>();
    private List<Coordinates> moves = new ArrayList<>();
    private String startPlacement;

    public Board(String startPlacement) {
        this.startPlacement = startPlacement;
        generateBoard(this.startPlacement);
    }

    public Tile[][] getBoard() {
        return board;
    }

    public List<Piece> getPieces() {
        return pieces;
    }

    public void generateBoard(String startPlacement) {
        this.board = new Tile[8][8];
        PieceFactory pieceFactory = new PieceFactory();

        String piecesPart = startPlacement.split(" ")[0];
        String[] boardRows = piecesPart.split("/");

        int vertical = 0;
        for (String row : boardRows) {
            int horizontal = 0;
            for (int verticalTemp = 0; verticalTemp < row.length(); verticalTemp++) {
                Piece piece = pieceFactory.createPiece(row.charAt(verticalTemp), new Coordinates(vertical, horizontal));

                if (piece == null) {
                    for (int horizontalTemp = 0; horizontalTemp < (row.charAt(verticalTemp) - 48); horizontalTemp++) {
                        this.board[vertical][horizontal] = new Tile(new Coordinates(vertical, horizontal), null);
                        horizontal++;
                    }
                    horizontal--;
                } else {
                    this.board[vertical][horizontal] = new Tile(piece.getCoordinates(), piece);
                    this.pieces.add(piece);
                }
                horizontal++;
            }
            vertical++;
        }
    }

    public boolean isCorrectMoveFrom(Color color, Coordinates coordinates) {
        Piece piece = this.board[coordinates.getY()][coordinates.getX()].getPiece();

        return piece != null && piece.getPieceColor() == color && !piece.calculateAllAvailableCoordinates(this).isEmpty();
    }

    public boolean isCorrectMoveTo(Coordinates from, Coordinates to) {
        Piece piece = this.board[from.getY()][from.getX()].getPiece();

        Set<Coordinates> availableCoordinates = piece.calculateAllAvailableCoordinates(this);
        if (availableCoordinates.isEmpty()) {
            return false;
        }

        for (Coordinates temp : availableCoordinates) {
            if (temp.equals(to)) return true;
        }

        return false;
    }

    public void movePiece(Coordinates from, Coordinates to) {
        this.moves.add(from);
        this.moves.add(to);
        Piece piece = this.board[from.getY()][from.getX()].getPiece();
        this.pieces.remove(this.board[to.getY()][to.getX()].getPiece());
        removePiece(to);
        piece.setCoordinates(to);
        setPiece(piece, to);
        removePiece(from);
    }

    public void removePiece(Coordinates coordinates) {
        this.board[coordinates.getY()][coordinates.getX()].setPiece(null);
    }

    public void setPiece(Piece piece, Coordinates coordinates) {
        this.board[coordinates.getY()][coordinates.getX()].setPiece(piece);
    }

    public List<Piece> getPiecesByColor(Color color) {
        List<Piece> oneColorPieces = new ArrayList<>();

        for (Piece temp : this.pieces) {
            if (temp.getPieceColor() == color) {
                oneColorPieces.add(temp);
            }
        }

        return oneColorPieces;
    }

    public boolean isTileAttackedByColor(Coordinates coordinates, Color color) {
        List<Piece> oneColorPieces = getPiecesByColor(color);
        for (Piece temp : oneColorPieces) {
            Set<Coordinates> attackedTiles = temp.getAttackedTiles(this);
            if (attackedTiles.contains(coordinates)) {
                return true;
            }
        }

        return false;
    }

    public boolean isKingAttackedAfterMove(Color color, Coordinates from, Coordinates to) {
        Board tempBoard = this.copy();
        tempBoard.movePiece(from, to);

        Piece king = null;
        for (Piece temp : tempBoard.getPiecesByColor(color)) {
            if (temp instanceof King) king = temp;
        }

        return tempBoard.isTileAttackedByColor(king.getCoordinates(), color.opposite());
    }

    public Board copy() {
        Board copiedBoard = new Board(this.startPlacement);

        for (int i = 0; i < moves.size(); i += 2) {
            copiedBoard.movePiece(moves.get(i), moves.get(i + 1));
        }

        return copiedBoard;
    }
}
