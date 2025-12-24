import java.util.*;

public class SnakeGame {

    private final int rows;
    private final int cols;
    private final List<Position> foodList;
    private int foodIndex;

    private Deque<Position> snake;
    private Set<Position> snakeSet;

    private int score;

    public SnakeGame(int rows, int cols, int[][] food) {
        this.rows = rows;
        this.cols = cols;

        this.foodList = new ArrayList<>();
        for (int[] f : food) {
            foodList.add(new Position(f[0], f[1]));
        }

        this.foodIndex = 0;
        this.score = 0;

        this.snake = new LinkedList<>();
        this.snakeSet = new HashSet<>();

        Position start = new Position(0, 0);
        snake.addFirst(start);
        snakeSet.add(start);
    }

    public int move(String direction) {
        Position head = snake.peekFirst();
        int newRow = head.getRow();
        int newCol = head.getCol();

        switch (direction) {
            case "U": newRow--; break;
            case "D": newRow++; break;
            case "L": newCol--; break;
            case "R": newCol++; break;
            default: throw new IllegalArgumentException("Invalid direction");
        }

        Position newHead = new Position(newRow, newCol);

        // 1️⃣ Wall collision
        if (newRow < 0 || newRow >= rows || newCol < 0 || newCol >= cols) {
            return -1;
        }

        // Remove tail temporarily (important for self-collision case)
        Position tail = snake.peekLast();
        snakeSet.remove(tail);

        // 2️⃣ Self collision
        if (snakeSet.contains(newHead)) {
            return -1;
        }

        // Add new head
        snake.addFirst(newHead);
        snakeSet.add(newHead);

        // 3️⃣ Food check
        if (foodIndex < foodList.size() &&
                newHead.equals(foodList.get(foodIndex))) {
            score++;
            foodIndex++;
            // Snake grows → add tail back
            snakeSet.add(tail);
        } else {
            // Normal move → remove tail
            snake.pollLast();
        }

        return score;
    }
}
