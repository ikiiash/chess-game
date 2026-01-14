package sk.tuke.gamestudio.game.chess.core;

import java.util.Objects;

public class Coordinates {
    private int X;
    private int Y;

    public Coordinates(int Y, int X) {
        this.X = X;
        this.Y = Y;
    }

    public int getX() {
        return X;
    }

    public int getY() {
        return Y;
    }

    public boolean isValid() {
        return this.X >= 0 && this.X <= 7 && this.Y >= 0 && this.Y <= 7;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates that = (Coordinates) o;
        return X == that.X && Y == that.Y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(X, Y);
    }
}
