package org.example;

import java.util.Objects;

public class Position {
    public final int row;
    public final int column;

    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public Position move(Direction direction) {
        return switch (direction) {
            case UP -> new Position(row - 1, column);
            case DOWN -> new Position(row + 1, column);
            case LEFT -> new Position(row, column - 1);
            case RIGHT -> new Position(row, column + 1);
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Position position)) return false;
        return position.row == row && position.column == column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
}
