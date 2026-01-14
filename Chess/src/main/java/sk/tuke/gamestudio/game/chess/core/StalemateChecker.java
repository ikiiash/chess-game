package sk.tuke.gamestudio.game.chess.core;

import sk.tuke.gamestudio.game.chess.pieces.Piece;

import java.util.List;
import java.util.Set;

public class StalemateChecker extends GameStateChecker {
    @Override
    public GameState checkGameState(Board board, Color color) {
        List<Piece> pieces = board.getPiecesByColor(color);

        for (Piece temp : pieces) {
            Set<Coordinates> availableCoordinates = temp.calculateAllAvailableCoordinates(board);

            if (!availableCoordinates.isEmpty()) {
                return GameState.PLAYING;
            }
        }

        return GameState.STALEMATE;
    }
}
