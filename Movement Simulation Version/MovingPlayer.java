// -------------------------------------------------------
// 2. Updated Player with Random Walk & Distance Checking
// -------------------------------------------------------
import java.util.Random;

class MovingPlayer implements Runnable {
    private String playerName;
    private Ball.Color teamColor;
    private Ball[] court;

    // Position & Movement bounds 
    private int courtWidth, courtLength;
    private double playerX, playerY;
    private double tagThreshold;
    private double movementSpeed;    // How far player can move per clock tick

    private volatile boolean running = true;
    private Random random;

    public MovingPlayer(String name, Ball.Color color, Ball[] court, int width, int length, double threshold, double speed) {
        this.playerName = name;
        this.teamColor = color;
        this.court = court;
        this.courtWidth = width;
        this.courtLength = length;
        this.tagThreshold = threshold;
        this.movementSpeed = speed;
        this.random = new Random();
        
        // Initiate player at a random location
        this.playerX = random.nextInt(width);
        this.playerY = random.nextInt(length);
    }

    public void stopPlaying() { 
        this.running = false; 
    }

    // Helper to calculate the Euclidean distance
    private double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.hypot(x1 - x2, y1 - y2);
    }

    // Updated player behaviour with movement simulation
    @Override
    public void run() {
        int n = court.length;
        while (running) {
            // 1. Simulate Movement (Random Walk)
            // Move randomly by adjusting X and Y by a value between -speed and +speed
            playerX += (random.nextDouble() * 2 * movementSpeed) - movementSpeed;
            playerY += (random.nextDouble() * 2 * movementSpeed) - movementSpeed;

            // Make sure player stays within court bounds
            playerX = Math.max(0, Math.min(courtWidth, playerX));
            playerY = Math.max(0, Math.min(courtLength, playerY));

            // 2. Try to select a random ball
            int targetIndex = random.nextInt(n);   
            Ball targetBall = court[targetIndex];

            // 3. Mathematical Distance Check
            double distance = calculateDistance(playerX, playerY, targetBall.getX(), targetBall.getY());

            // 4. Attempt to tag ONLY if within threshold
            if (distance <= tagThreshold) {
                targetBall.tagBall(teamColor);
            }

            // Tiny sleep to simulate natural movement/effort
            try {
                Thread.sleep(1); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}