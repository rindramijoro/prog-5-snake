package org.example;

import java.util.LinkedList;

public class Snake {

    private final LinkedList<Position> body = new LinkedList<>();
    private Direction direction = Direction.RIGHT;

    public Snake(Position start) {
        body.add(start);
        body.add(new Position(start.row, start.column - 1));
        body.add(new Position(start.row, start.column - 2));
    }

    public Position getHead() {
        return body.getFirst();
    }

    public LinkedList<Position> getBody() {
        return body;
    }

    public void setDirection(Direction dir) {
        if ((dir == Direction.UP && direction == Direction.DOWN) ||
                (dir == Direction.DOWN && direction == Direction.UP) ||
                (dir == Direction.LEFT && direction == Direction.RIGHT) ||
                (dir == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        this.direction = dir;
    }

    public Direction getDirection() {
        return direction;
    }

    public void move(boolean grow) {
        Position newHead = getHead().move(direction);
        body.addFirst(newHead);

        if (!grow) body.removeLast();
    }

    public boolean isCollidingWithItself() {
        Position head = getHead();
        return body.stream().skip(1).anyMatch(p -> p.equals(head));
    }
}
