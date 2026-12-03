    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.*;
    import java.util.LinkedList;
    import java.util.Random;

    public class SnakeGame extends JPanel implements ActionListener {

        private final int TILE_SIZE = 25; // size of the snake's body part (e.g., diameter of circle)
        private final int WIDTH = 600;
        private final int HEIGHT = 600;
        private final int NUM_TILES_X = WIDTH / TILE_SIZE;
        private final int NUM_TILES_Y = HEIGHT / TILE_SIZE;
        private final LinkedList<Point> snake;
        private Point food;
        private int direction;
        private boolean gameOver;
        private Timer timer;

        private static final int UP = 0;
        private static final int DOWN = 1;
        private static final int LEFT = 2;
        private static final int RIGHT = 3;

        public SnakeGame() {
            setPreferredSize(new Dimension(WIDTH, HEIGHT));
            setBackground(Color.BLACK);
            setFocusable(true);

            snake = new LinkedList<>();
            snake.add(new Point(5, 5));  // Snake starts at (5, 5)

            direction = RIGHT;  // Snake starts moving to the right
            spawnFood();

            gameOver = false;
            timer = new Timer(100, this); // 100ms tick, adjust speed
            timer.start();

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (gameOver) return;

                    int key = e.getKeyCode();
                    if (key == KeyEvent.VK_UP && direction != DOWN) {
                        direction = UP;
                    } else if (key == KeyEvent.VK_DOWN && direction != UP) {
                        direction = DOWN;
                    } else if (key == KeyEvent.VK_LEFT && direction != RIGHT) {
                        direction = LEFT;
                    } else if (key == KeyEvent.VK_RIGHT && direction != LEFT) {
                        direction = RIGHT;
                    }
                }
            });
        }

        private void spawnFood() {
            Random rand = new Random();
            int x = rand.nextInt(NUM_TILES_X);
            int y = rand.nextInt(NUM_TILES_Y);
            food = new Point(x, y);
        }

        private void moveSnake() {
            Point head = snake.getFirst();
            Point newHead = null;

            switch (direction) {
                case UP:
                    newHead = new Point(head.x, head.y - 1);
                    break;
                case DOWN:
                    newHead = new Point(head.x, head.y + 1);
                    break;
                case LEFT:
                    newHead = new Point(head.x - 1, head.y);
                    break;
                case RIGHT:
                    newHead = new Point(head.x + 1, head.y);
                    break;
            }

            // Check for collision with walls or self
            if (newHead.x < 0 || newHead.x >= NUM_TILES_X || newHead.y < 0 || newHead.y >= NUM_TILES_Y || snake.contains(newHead)) {
                gameOver = true;
                return;
            }

            snake.addFirst(newHead);

            // Check if snake eats food
            if (newHead.equals(food)) {
                spawnFood();
            } else {
                snake.removeLast();
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                moveSnake();
                repaint();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (gameOver) {
                g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 30));
                g.drawString("Game Over!", WIDTH / 2 - 90, HEIGHT / 2);
                return;
            }

            // Draw snake (more realistic, cylindrical segments like a real snake)
            Point head = snake.getFirst();

            // Draw the head with a more realistic shape (snake-like, rounded)
            g.setColor(Color.YELLOW);
            g.fillOval(head.x * TILE_SIZE, head.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);  // Head

            // Draw the body using oval shapes (to simulate a cylindrical body)
            for (int i = 1; i < snake.size(); i++) {
                Point bodySegment = snake.get(i);
                g.setColor(Color.GREEN);
                g.fillOval(bodySegment.x * TILE_SIZE, bodySegment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);  // Body parts
            }

            // Draw food (round shape for realism)
            g.setColor(Color.RED);
            g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        public static void main(String[] args) {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(game);
            frame.pack();
            frame.setVisible(true);
        }
    }
