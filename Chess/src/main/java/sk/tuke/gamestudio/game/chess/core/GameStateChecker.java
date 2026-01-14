package sk.tuke.gamestudio.game.chess.core;

public abstract class GameStateChecker {
    public abstract GameState checkGameState(Board board, Color color);
}
