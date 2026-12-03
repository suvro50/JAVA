import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;
import java.util.Random;

public class SnakeGame extends JFrame {
    private static final int TILE_SIZE = 20; // Size of each tile
    private static final int GRID_WIDTH = 30; // Grid width (in tiles)
    private static final int GRID_HEIGHT = 20; // Grid height (in tiles)
    private static final int GAME_SPEED = 150; // Game speed (milliseconds per frame)

    private LinkedList<Point> snake; // Snake body (linked list of points)
    private Point food; // Food position
    private char direction; // Current direction of the snake
    private boolean isGameOver; // Game over flag

    public SnakeGame() {
        setTitle("Snake Game");
        setSize(GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setResizable(false);

        snake = new LinkedList<>();
        direction = 'R'; // Start moving right
        isGameOver = false;

        // Initialize snake with 3 tiles
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
        snake.add(new Point(3, 5));

        spawnFood(); // Spawn the first food

        // Add key listener for direction control
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        if (direction != 'D') direction = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        if (direction != 'U') direction = 'D';
                        break;
                    case KeyEvent.VK_LEFT:
                        if (direction != 'R') direction = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (direction != 'L') direction = 'R';
                        break;
                }
            }
        });

        // Game loop
        new Timer(GAME_SPEED, e -> {
            if (!isGameOver) {
                moveSnake();
                checkCollision();
                repaint();
            }
        }).start();
    }

    // Move the snake in the current direction
    private void moveSnake() {
        Point head = snake.getFirst();
        Point newHead = new Point(head);

        switch (direction) {
            case 'U':
                newHead.y--;
                break;
            case 'D':
                newHead.y++;
                break;
            case 'L':
                newHead.x--;
                break;
            case 'R':
                newHead.x++;
                break;
        }

        snake.addFirst(newHead); // Add new head

        // Check if the snake eats the food
        if (newHead.equals(food)) {
            spawnFood(); // Spawn new food
        } else {
            snake.removeLast(); // Remove tail if no food is eaten
        }
    }

    // Check for collisions with walls or itself
    private void checkCollision() {
        Point head = snake.getFirst();

        // Check wall collision
        if (head.x < 0 || head.x >= GRID_WIDTH || head.y < 0 || head.y >= GRID_HEIGHT) {
            isGameOver = true;
        }

        // Check self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                isGameOver = true;
                break;
            }
        }
    }

    // Spawn food at a random position
    private void spawnFood() {
        Random random = new Random();
        int x, y;
        do {
            x = random.nextInt(GRID_WIDTH);
            y = random.nextInt(GRID_HEIGHT);
        } while (snake.contains(new Point(x, y))); // Ensure food doesn't spawn on the snake
        food = new Point(x, y);
    }

    @Override
    public void paint(Graphics g) {
        // Use double buffering to avoid flickering
        Image buffer = createImage(getWidth(), getHeight());
        Graphics bufferGraphics = buffer.getGraphics();
        drawGame(bufferGraphics); // Draw the game on the buffer
        g.drawImage(buffer, 0, 0, this); // Draw the buffer on the screen
    }

    // Draw the game on the buffer
    private void drawGame(Graphics g) {
        // Draw the grid
        for (int x = 0; x < GRID_WIDTH; x++) {
            for (int y = 0; y < GRID_HEIGHT; y++) {
                g.setColor((x + y) % 2 == 0 ? new Color(200, 200, 200) : new Color(220, 220, 220));
                g.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        // Draw the snake
        g.setColor(new Color(0, 128, 0)); // Green color
        for (Point p : snake) {
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        // Draw the food
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        // Draw game over message
        if (isGameOver) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            String message = "Game Over!";
            int messageWidth = g.getFontMetrics().stringWidth(message);
            g.drawString(message, (getWidth() - messageWidth) / 2, getHeight() / 2);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.setVisible(true);
        });
    }
}