package sk.tuke.gamestudio.game.chess.core;

import sk.tuke.gamestudio.game.chess.pieces.King;
import sk.tuke.gamestudio.game.chess.pieces.Piece;

import java.util.List;
import java.util.Set;

public class CheckmateChecker extends GameStateChecker {
    @Override
    public GameState checkGameState(Board board, Color color) {
        Piece king = null;
        for (Piece temp : board.getPiecesByColor(color)) {
            if (temp instanceof King) king = temp;
        }

        if (!board.isTileAttackedByColor(king.getCoordinates(), color.opposite())) {
            return GameState.PLAYING;
        }

        List<Piece> pieces = board.getPiecesByColor(color);
        for (Piece tempPiece : pieces) {
            Set<Coordinates> availableCoordinates = tempPiece.calculateAllAvailableCoordinates(board);

            for (Coordinates tempCoordinate : availableCoordinates) {
                Board tempBoard = board.copy();
                tempBoard.movePiece(tempPiece.getCoordinates(), tempCoordinate);

                Piece tempKing = null;
                for (Piece temp : tempBoard.getPiecesByColor(color)) {
                    if (temp instanceof King) tempKing = temp;
                }

                if (!tempBoard.isTileAttackedByColor(tempKing.getCoordinates(), color.opposite())) {
                    return GameState.PLAYING;
                }
            }
        }

        return color == Color.WHITE ? GameState.WIN_BLACK : GameState.WIN_WHITE;
    }
}
