Overview
This project is a complete implementation of the classic Snake arcade game. The player controls a snake around a board, aiming to eat apples to grow longer and increase their score. The game ends if the snake collides with itself or the walls. This project was developed as part of a Software Development course to demonstrate proficiency in object-oriented programming, GUI development, and game logic implementation in Java.

Main Objectives:

1.To understand and apply object-oriented programming (OOP) principles in Java.
2.To learn GUI development using Java Swing and AWT.
3.To implement real-time keyboard input handling for user control.
3.To develop core game mechanics like movement, collision detection, and scoring.

Technologies Used
1.Programming Language: Java (JDK 17 or higher)
2.GUI Framework: Java Swing (JFrame, JPanel, JButton) and AWT (Graphics, Event Handling)
3.IDE: NetBeans (can be developed in any IDE like IntelliJ IDEA or Eclipse)
4.Version Control: Git

Features
1.Intuitive Controls: Control the snake using the keyboard arrow keys (↑, ↓, ←, →).
2.Collision Detection: Game ends on collision with walls or the snake's own body.
3.Scoring System: Score increases each time an apple is consumed.
4.Dynamic Apple Spawn: Apples spawn at random locations on the board after being eaten.
5.Game States: Clean Start, Play, and Game Over screens with buttons to Start and Restart.
6.Visual Feedback: Distinct graphics for the snake's head, body, and the apple.

How to Run
Prerequisites
Ensure you have the Java Development Kit (JDK) version 17 or higher installed on your system.
You can check by running javac -version in your terminal or command prompt.
(Optional) An IDE like NetBeans, IntelliJ IDEA, or Eclipse is recommended for easy execution.
Running from an IDE (Recommended)
Clone or Download the project files to your computer.
Open the project in your IDE (e.g., NetBeans).
Locate the main class: SnakeGame.java (located in the snakegame package).
Run the file. The IDE will compile and execute the game automatically.

Run the game:
java snakegame.SnakeGame

Gameplay Instructions
1.Click the "Start Game" button on the initial screen.
2.Use the Arrow Keys (↑, ↓, ←, →) on your keyboard to control the direction of the snake.
3.Guide the snake to eat the red apple to grow longer and increase your score.
4.Avoid hitting the walls and avoid colliding with the snake's own body.
5.When the game ends, your final score will be displayed. Click the "Restart" button to play again.

Project Structure
1.The project consists of two primary Java classes:
2.SnakeGame.java: The main driver class that sets up the application window (JFrame).
3.Board.java: The core game class that extends JPanel. It contains all game logic, including:
4.Game state management (initialization, playing, game over).
5.Painting components (snake, apple, score).
6.Handling keyboard inputs via a KeyAdapter.
7.Managing the game loop using a Timer.
8.Checking for collisions and apple consumption.

text
src/
└── snakegame/
    ├── SnakeGame.java         // Main application window
    ├── Board.java            // Core game logic and panel
    └── icons/                // Directory for image assets (apple, dot, head)
        ├── apple.png
        ├── dot.png
        └── head.png

Challenges & Solutions
Challenge: Smooth Movement and Rendering

Solution: Used a javax.swing.Timer to create a consistent game loop (actionPerformed method) that updates the game state and triggers repaints at fixed intervals, ensuring smooth animation.

Challenge: Preventing Illegal Moves

Solution: Implemented logic in the KeyAdapter to check the current direction before allowing a new one. For example, the snake cannot immediately reverse direction from Right to Left.

Challenge: Managing Snake Growth

Solution: Used arrays (x[] and y[]) to store the coordinates of each segment. Movement is handled by shifting all segment positions forward and then updating the head based on direction. Growth is achieved by simply increasing the dots counter.

Challenge: Organizing Game States

Solution: Used boolean flags (inGame, gameStarted) to manage transitions between the start screen, active gameplay, and game-over screen. The paintComponent method checks these flags to decide what to draw.
