package com.games.models;

import java.util.*;

public class Breakout {
    private int width;
    private int height;
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;
    private int score;
    private int lives;
    private boolean gameOver;
    private boolean won;
    
    public Breakout(int width, int height) {
        this.width = width;
        this.height = height;
        this.paddle = new Paddle(width / 2, height - 2);
        this.ball = new Ball(width / 2, height / 2, 1, -1);
        this.bricks = new ArrayList<>();
        this.score = 0;
        this.lives = 3;
        this.gameOver = false;
        this.won = false;
        
        initializeBricks();
    }
    
    private void initializeBricks() {
        int brickRows = 5;
        int brickCols = 10;
        int brickWidth = width / brickCols;
        int brickHeight = 3;
        
        for (int row = 0; row < brickRows; row++) {
            for (int col = 0; col < brickCols; col++) {
                int x = col * brickWidth;
                int y = row * brickHeight + 2;
                bricks.add(new Brick(x, y, brickWidth, brickHeight, row + 1));
            }
        }
    }
    
    public void update() {
        if (gameOver) {
            return;
        }
        
        // Move ball
        ball.move();
        
        // Check wall collisions
        if (ball.getX() <= 0 || ball.getX() >= width - 1) {
            ball.reverseX();
        }
        if (ball.getY() <= 0) {
            ball.reverseY();
        }
        
        // Check paddle collision
        if (ball.getY() >= paddle.getY() && 
            ball.getX() >= paddle.getX() - paddle.getWidth() / 2 && 
            ball.getX() <= paddle.getX() + paddle.getWidth() / 2) {
            ball.reverseY();
        }
        
        // Check brick collisions
        Iterator<Brick> iterator = bricks.iterator();
        while (iterator.hasNext()) {
            Brick brick = iterator.next();
            if (brick.isAlive() && isColliding(ball, brick)) {
                brick.destroy();
                ball.reverseY();
                score += brick.getPoints();
                iterator.remove();
            }
        }
        
        // Check if ball fell
        if (ball.getY() >= height) {
            lives--;
            if (lives <= 0) {
                gameOver = true;
            } else {
                resetBall();
            }
        }
        
        // Check win condition
        if (bricks.isEmpty()) {
            won = true;
            gameOver = true;
        }
    }
    
    private boolean isColliding(Ball ball, Brick brick) {
        return ball.getX() >= brick.getX() && 
               ball.getX() <= brick.getX() + brick.getWidth() &&
               ball.getY() >= brick.getY() && 
               ball.getY() <= brick.getY() + brick.getHeight();
    }
    
    private void resetBall() {
        ball.setX(width / 2);
        ball.setY(height / 2);
        ball.setDx(1);
        ball.setDy(-1);
    }
    
    public void movePaddleLeft() {
        if (paddle.getX() > paddle.getWidth() / 2) {
            paddle.moveLeft();
        }
    }
    
    public void movePaddleRight() {
        if (paddle.getX() < width - paddle.getWidth() / 2) {
            paddle.moveRight();
        }
    }
    
    public void printGame() {
        System.out.println("Score: " + score + " | Lives: " + lives);
        System.out.println("+".repeat(width + 2));
        
        for (int y = 0; y < height; y++) {
            System.out.print("|");
            for (int x = 0; x < width; x++) {
                char cell = ' ';
                
                // Draw ball
                if (x == ball.getX() && y == ball.getY()) {
                    cell = 'O';
                }
                // Draw paddle
                else if (y == paddle.getY() && 
                        x >= paddle.getX() - paddle.getWidth() / 2 && 
                        x <= paddle.getX() + paddle.getWidth() / 2) {
                    cell = '=';
                }
                // Draw bricks
                else {
                    for (Brick brick : bricks) {
                        if (brick.isAlive() && 
                            x >= brick.getX() && x < brick.getX() + brick.getWidth() &&
                            y >= brick.getY() && y < brick.getY() + brick.getHeight()) {
                            cell = '#';
                            break;
                        }
                    }
                }
                
                System.out.print(cell);
            }
            System.out.println("|");
        }
        
        System.out.println("+".repeat(width + 2));
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public boolean isWon() {
        return won;
    }
    
    public int getScore() {
        return score;
    }
    
    public int getLives() {
        return lives;
    }
    
    public static class Paddle {
        private int x, y, width;
        
        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.width = 8;
        }
        
        public void moveLeft() { x--; }
        public void moveRight() { x++; }
        
        public int getX() { return x; }
        public int getY() { return y; }
        public int getWidth() { return width; }
    }
    
    public static class Ball {
        private int x, y, dx, dy;
        
        public Ball(int x, int y, int dx, int dy) {
            this.x = x;
            this.y = y;
            this.dx = dx;
            this.dy = dy;
        }
        
        public void move() {
            x += dx;
            y += dy;
        }
        
        public void reverseX() { dx = -dx; }
        public void reverseY() { dy = -dy; }
        
        public int getX() { return x; }
        public int getY() { return y; }
        public int getDx() { return dx; }
        public int getDy() { return dy; }
        
        public void setX(int x) { this.x = x; }
        public void setY(int y) { this.y = y; }
        public void setDx(int dx) { this.dx = dx; }
        public void setDy(int dy) { this.dy = dy; }
    }
    
    public static class Brick {
        private int x, y, width, height, points;
        private boolean alive;
        
        public Brick(int x, int y, int width, int height, int points) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.points = points;
            this.alive = true;
        }
        
        public void destroy() { alive = false; }
        public boolean isAlive() { return alive; }
        
        public int getX() { return x; }
        public int getY() { return y; }
        public int getWidth() { return width; }
        public int getHeight() { return height; }
        public int getPoints() { return points; }
    }
}
