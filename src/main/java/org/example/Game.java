package org.example;

public class Game {
    public static final int screenHeigth = 20;
    public static final int screenWidth = 40;
    public static final int delay = 120;
    public static final char border = 'X';
    public static final char snakeBody = '#';
    public static final char foodAppearance = '*';
    public static final char empty = ' ';
    private final Snake snake;
    private final Food food;
    private int score = 0;

    public Game() {
        snake = new Snake(new Position(10, 10));
        food = new Food(screenHeigth, screenWidth);
    }

    public void start() throws Exception {
        while (true) {
            handleInput();
            updateLogic();
            render();
            Thread.sleep(delay);
        }
    }

    private void handleInput() throws Exception {
        if (System.in.available() == 0) return;
        char input = (char) System.in.read();

        switch (input) {
            case 'w' -> snake.setDirection(Direction.UP);
            case 's' -> snake.setDirection(Direction.DOWN);
            case 'a' -> snake.setDirection(Direction.LEFT);
            case 'd' -> snake.setDirection(Direction.RIGHT);
        }
    }

    private void updateLogic() {
        Position nextHead = snake.getHead().move(snake.getDirection());

        if (nextHead.row <= 0 || nextHead.row >= screenHeigth - 1 ||
                nextHead.column <= 0 || nextHead.column >= screenWidth - 1) {
            gameOver();
        }

        if (snake.isCollidingWithItself()) {
            gameOver();
        }

        boolean grow = nextHead.equals(food.getPosition());
        if (grow) {
            score++;
            food.respawn(screenHeigth, screenWidth);
        }

        snake.move(grow);
    }

    private void render() {
        char[][] grid = new char[screenHeigth][screenWidth];

        for (int i = 0; i < screenHeigth; i++)
            for (int j = 0; j < screenWidth; j++)
                grid[i][j] = empty;

        for (int i = 0; i < screenHeigth; i++) {
            grid[i][0] = border;
            grid[i][screenWidth - 1] = border;
        }
        for (int j = 0; j < screenWidth; j++) {
            grid[0][j] = border;
            grid[screenHeigth - 1][j] = border;
        }

        Position foodPosition = food.getPosition();
        grid[foodPosition.row][foodPosition.column] = foodAppearance;

        for (Position position : snake.getBody()) {
            grid[position.row][position.column] = snakeBody;
        }

        System.out.print("\033[H\033[2J");
        System.out.flush();

        StringBuilder stringBuilder = new StringBuilder();
        for (char[] row : grid) {
            stringBuilder.append(row).append("\n");
        }

        System.out.println(stringBuilder);
        System.out.println("Score: " + score);
    }

    private void gameOver() {
        System.out.println("GAME OVER!!! :(");
        System.exit(0);
    }
}
