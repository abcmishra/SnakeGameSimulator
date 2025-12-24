public class Main {
    public static void main(String[] args) {
        int[][] food = {{1,2}, {0,1}};
        SnakeGame game = new SnakeGame(3, 3, food);

        System.out.println(game.move("R")); // 0
        System.out.println(game.move("D")); // 0
        System.out.println(game.move("R")); // 1 (eats food)
        System.out.println(game.move("U")); // 1
        System.out.println(game.move("L")); // 2 (eats food)
    }
}
