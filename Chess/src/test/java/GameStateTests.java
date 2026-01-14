import org.junit.jupiter.api.Test;
import sk.tuke.gamestudio.game.chess.core.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameStateTests {
    @Test
    public void checkmateTest() {
        Board board = new Board("rnb1kbnr/pppp1ppp/4p3/8/6Pq/5P2/PPPPP2P/RNBQKBNR w KQkq - 0 1");
        CheckmateChecker checkmateChecker = new CheckmateChecker();
        GameState gameState = checkmateChecker.checkGameState(board, Color.WHITE);
        assertEquals(gameState, GameState.WIN_BLACK);
    }

    @Test
    public void stalemateTest() {
        Board board = new Board("3k4/1q6/8/8/8/8/2r5/K7 w - - 0 1");
        StalemateChecker stalemateChecker = new StalemateChecker();
        GameState gameState = stalemateChecker.checkGameState(board, Color.WHITE);
        assertEquals(gameState, GameState.STALEMATE);
    }
}
