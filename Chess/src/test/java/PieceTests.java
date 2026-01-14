import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Coordinates;
import sk.tuke.gamestudio.game.chess.pieces.King;
import sk.tuke.gamestudio.game.chess.pieces.Piece;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PieceTests {
    @Test
    public void pieceAllAvailableCoordinates() {
        Board board = new Board("k7/8/8/8/8/2r5/3P4/7K w - - 0 1");
        Piece piece = board.getBoard()[6][3].getPiece();
        Set<Coordinates> availableCoordinates = piece.calculateAllAvailableCoordinates(board);

        assert (availableCoordinates.contains(new Coordinates(5,2)));
        assert (availableCoordinates.contains(new Coordinates(5,3)));
        assert (availableCoordinates.contains(new Coordinates(4,3)));
    }

    @Test
    public void pieceAttackedTiles() {
        Board board = new Board("k7/8/8/8/8/8/1ppp4/2q1KP2 w - - 0 1");
        Piece piece = board.getBoard()[7][2].getPiece();
        Set<Coordinates> attackedTiles = piece.getAttackedTiles(board);

        assert (attackedTiles.contains(new Coordinates(7,0)));
        assert (attackedTiles.contains(new Coordinates(7,1)));
        assert (attackedTiles.contains(new Coordinates(7,3)));
        assert (attackedTiles.contains(new Coordinates(7,4)));
        assert (attackedTiles.contains(new Coordinates(6,2)));
        assert (attackedTiles.contains(new Coordinates(6,1)));
        assert (attackedTiles.contains(new Coordinates(6,3)));
        assert (attackedTiles.contains(new Coordinates(7,5)));
        assertEquals(attackedTiles.size(), 8);
    }

    @Test
    public void isKingCannotMove() {
        Board board = new Board("3k4/8/8/8/8/5n2/8/7K w - - 0 1");
        King king = (King) board.getBoard()[7][7].getPiece();

        Set<Coordinates> coordinates = king.calculateAllAvailableCoordinates(board);
        assert (!coordinates.contains(new Coordinates(7,6)));
    }
}
