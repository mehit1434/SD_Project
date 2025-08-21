package snakegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board extends JPanel implements ActionListener {
    
    // Game constants
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RANDOM_POSITION = 29;
    private static final int DELAY = 140;

    // Game elements
    private Image apple, dot, head;
    private int appleX, appleY;
    private final int[] x = new int[ALL_DOTS];
    private final int[] y = new int[ALL_DOTS];
    
    // Game state
    private int dots;
    private int score;
    private boolean inGame = false;
    private boolean gameStarted = false;
    private Timer timer;
    
    // Directions
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    
    // UI Components
    private JButton startButton;
    private JButton restartButton;

    public Board() {
        initBoard();
    }

    private void initBoard() {
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        setLayout(null);
        addKeyListener(new GameKeyAdapter());

        createButtons();
        loadImages();
    }

    private void createButtons() {
        startButton = new JButton("Start Game");
        startButton.setBounds(100, 120, 100, 30);
        startButton.setBackground(Color.GREEN);
        startButton.setForeground(Color.BLACK);
        startButton.addActionListener(e -> startGame());
        add(startButton);

        restartButton = new JButton("Restart");
        restartButton.setBounds(100, 180, 100, 30);
        restartButton.setBackground(Color.GREEN);
        restartButton.setForeground(Color.BLACK);
        restartButton.setVisible(false);
        restartButton.addActionListener(e -> restartGame());
        add(restartButton);
    }

    private void loadImages() {
        ImageIcon appleIcon = new ImageIcon(getClass().getResource("/snakegame/icons/apple.png"));
        ImageIcon dotIcon = new ImageIcon(getClass().getResource("/snakegame/icons/dot.png"));
        ImageIcon headIcon = new ImageIcon(getClass().getResource("/snakegame/icons/head.png"));

        apple = appleIcon.getImage();
        dot = dotIcon.getImage();
        head = headIcon.getImage();
    }

    private void startGame() {
        gameStarted = true;
        inGame = true;
        score = 0;
        dots = 3;
        
        // Initialize snake position
        for (int i = 0; i < dots; i++) {
            x[i] = 50 - i * DOT_SIZE;
            y[i] = 50;
        }
        
        // Initialize directions
        leftDirection = false;
        rightDirection = true;
        upDirection = false;
        downDirection = false;
        
        locateApple();
        startButton.setVisible(false);
        restartButton.setVisible(false);
        
        if (timer != null) {
            timer.stop();
        }
        timer = new Timer(DELAY, this);
        timer.start();
        
        requestFocus();
    }

    private void restartGame() {
        startGame();
    }

    private void locateApple() {
        appleX = (int)(Math.random() * RANDOM_POSITION) * DOT_SIZE;
        appleY = (int)(Math.random() * RANDOM_POSITION) * DOT_SIZE;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (gameStarted) {
            if (inGame) {
                drawGame(g);
            } else {
                drawGameOver(g);
            }
        } else {
            drawStartScreen(g);
        }
    }

    private void drawGame(Graphics g) {
        // Draw apple
        g.drawImage(apple, appleX, appleY, this);
        
        // Draw snake
        for (int i = 0; i < dots; i++) {
            if (i == 0) {
                g.drawImage(head, x[i], y[i], this);
            } else {
                g.drawImage(dot, x[i], y[i], this);
            }
        }
        
        // Draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("Score: " + score, 10, 15);
        
        Toolkit.getDefaultToolkit().sync();
    }

    private void drawStartScreen(Graphics g) {
        String title = "Snake Game";
        Font font = new Font("Arial", Font.BOLD, 20);
        FontMetrics metrics = g.getFontMetrics(font);
        
        g.setColor(Color.GREEN);
        g.setFont(font);
        g.drawString(title, (WIDTH - metrics.stringWidth(title)) / 2, 80);
    }

    private void drawGameOver(Graphics g) {
        String gameOverMsg = "Game Over!";
        String scoreMsg = "Score: " + score;
        Font font = new Font("Arial", Font.BOLD, 14);
        FontMetrics metrics = g.getFontMetrics(font);
        
        g.setColor(Color.RED);
        g.setFont(font);
        g.drawString(gameOverMsg, (WIDTH - metrics.stringWidth(gameOverMsg)) / 2, 140);
        g.drawString(scoreMsg, (WIDTH - metrics.stringWidth(scoreMsg)) / 2, 160);
        
        restartButton.setVisible(true);
    }

    private void move() {
        for (int i = dots; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        
        if (leftDirection) {
            x[0] -= DOT_SIZE;
        }
        if (rightDirection) {
            x[0] += DOT_SIZE;
        }
        if (upDirection) {
            y[0] -= DOT_SIZE;
        }
        if (downDirection) {
            y[0] += DOT_SIZE;
        }
    }

    private void checkApple() {
        if ((x[0] == appleX) && (y[0] == appleY)) {
            dots++;
            score++;
            locateApple();
        }
    }

    private void checkCollision() {
        // Check if snake hits itself
        for (int i = dots; i > 0; i--) {
            if ((i > 4) && (x[0] == x[i]) && (y[0] == y[i])) {
                inGame = false;
            }
        }
        
        // Check if snake hits walls
        if (x[0] >= WIDTH || x[0] < 0 || y[0] >= HEIGHT || y[0] < 0) {
            inGame = false;
        }
        
        if (!inGame) {
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }
        repaint();
    }

    private class GameKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (!inGame) return;
            
            int key = e.getKeyCode();
            
            if (key == KeyEvent.VK_LEFT && !rightDirection) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }
            if (key == KeyEvent.VK_RIGHT && !leftDirection) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }
            if (key == KeyEvent.VK_UP && !downDirection) {
                upDirection = true;
                leftDirection = false;
                rightDirection = false;
            }
            if (key == KeyEvent.VK_DOWN && !upDirection) {
                downDirection = true;
                leftDirection = false;
                rightDirection = false;
            }
        }
    }
}