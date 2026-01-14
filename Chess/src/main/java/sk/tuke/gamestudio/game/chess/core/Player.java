package sk.tuke.gamestudio.game.chess.core;

public class Player {
    private String name;
    private int score;
    private Color color;

    public Player(String name, Color color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public Color getColor() {
        return color;
    }
}
