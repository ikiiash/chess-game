package sk.tuke.gamestudio.game.chess.core;

public enum Color {
    BLACK,
    WHITE;

    public Color opposite() {
        return this == WHITE ? BLACK : WHITE;
    }
}
