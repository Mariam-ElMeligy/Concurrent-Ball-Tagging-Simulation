// ----------------------------
// 3. The Host
// ----------------------------
import java.util.Random;

public class MovementGame {
    public static void main(String[] args) {
        int numberOfBalls = 1000;
        long gameDurationMs = 120 * 1000; 

        // Court Dimensions & Rules
        int length = 1000;
        int width = 1000;
        double distanceThreshold = 50.0;   // must be within 50 units to tag
        double playerSpeed = 20.0;   // max units that could be moved per tick

        Random rand = new Random();

        System.out.println("Host: Initializing the court (" + width + "x" + length + ") with " + numberOfBalls + " white balls...");
        Ball[] court = new Ball[numberOfBalls];
        for (int i = 0; i < numberOfBalls; i++) {
            // Scatter balls randomly across the coordinate grid
            court[i] = new Ball(rand.nextInt(width), rand.nextInt(length));
        }

        MovingPlayer playerA = new MovingPlayer("Player A", Ball.Color.RED, court, width, length, distanceThreshold, playerSpeed);
        MovingPlayer playerB = new MovingPlayer("Player B", Ball.Color.BLUE, court, width, length, distanceThreshold, playerSpeed);

        Thread threadA = new Thread(playerA);
        Thread threadB = new Thread(playerB);

        System.out.println("Host: Starting the movement simulation...");
        threadA.start();
        threadB.start();

        try { 
            Thread.sleep(gameDurationMs); 
        } catch (InterruptedException e) { 
            e.printStackTrace(); 
        }

        System.out.println("Host: Time is up! Stopping players...");
        playerA.stopPlaying();
        playerB.stopPlaying();

        try {
            threadA.join();
            threadB.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        int redCount = 0;
        int blueCount = 0;
        for (Ball ball : court) {
            if (ball.getColor() == Ball.Color.RED) redCount++;
            else if (ball.getColor() == Ball.Color.BLUE) blueCount++;
        }

        System.out.println("\n--- Movement Simulation Results ---");
        System.out.println("Red Balls : " + redCount);
        System.out.println("Blue Balls: " + blueCount);
        System.out.println("Untouched : " + (numberOfBalls - redCount - blueCount));

        if (redCount > blueCount) System.out.println("Winner: Player A");
        else if (blueCount > redCount) System.out.println("Winner: Player B");
        else System.out.println("Result: Draw");
    }
}
