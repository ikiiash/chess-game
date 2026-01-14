import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.game.chess.core.Board;
import sk.tuke.gamestudio.game.chess.core.Color;
import sk.tuke.gamestudio.game.chess.core.Coordinates;
import sk.tuke.gamestudio.game.chess.pieces.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BoardTests {
    @Test
    public void isPiecesAdded() {
        Board board = new Board("4k3/8/7q/8/2n5/5P2/8/3K4 w - - 0 1");
        assert (board.getBoard()[0][4].getPiece() instanceof King);
        assert (board.getBoard()[2][7].getPiece() instanceof Queen);
        assert (board.getBoard()[4][2].getPiece() instanceof Knight);
        assert (board.getBoard()[5][5].getPiece() instanceof Pawn);
        assert (board.getBoard()[7][3].getPiece() instanceof King);
    }

    @Test
    public void isPieceMoved() {
        Board board = new Board("4k3/8/8/8/8/8/8/3K4 w - - 0 1");
        board.movePiece(new Coordinates(7, 3), new Coordinates(6, 4));
        assert (board.getBoard()[6][4].getPiece() instanceof King);
    }

    @Test
    public void sameColorPieces() {
        Board board = new Board("k7/8/8/8/8/4P1P1/3P4/3R3K w - - 0 1");
        List<Piece> sameColorPieces = board.getPiecesByColor(Color.WHITE);
        assertEquals(sameColorPieces.size(), 5);
    }

    @Test
    public void attackedTileByColor() {
        Board board = new Board("k7/8/2N5/8/8/8/8/7K w - - 0 1");
        boolean isAttacked = board.isTileAttackedByColor(new Coordinates(0, 1), Color.WHITE);
        assertTrue(isAttacked);
    }

    @Test
    public void isPieceRemoved() {
        Board board = new Board("k7/8/2N5/8/8/8/8/7K w - - 0 1");
        board.removePiece(new Coordinates(2, 2));
        assert (board.getBoard()[2][2].getPiece() == null);
    }
}
