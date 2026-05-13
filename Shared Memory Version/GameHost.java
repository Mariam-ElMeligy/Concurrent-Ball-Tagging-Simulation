// ---------------------------------------------------------
// Code C - The Game Host
// ---------------------------------------------------------
public class GameHost {
    public static void main(String[] args) {
        int numberOfBalls = 1000;   // Define n balls
        int gameDurationMs = 120 * 1000;   // 2 minutes in milliseconds

        System.out.println("Host: Initializing the court with " + numberOfBalls + " white balls...");
        Ball[] court = new Ball[numberOfBalls];
        for (int i = 0; i < numberOfBalls; i++) {
            court[i] = new Ball();
        }

        // Initialize Players
        Player playerA = new Player("Player A", Ball.Color.RED, court);
        Player playerB = new Player("Player B", Ball.Color.BLUE, court);

        // Each player gets its own execution thread
        Thread threadA = new Thread(playerA);
        Thread threadB = new Thread(playerB);

        System.out.println("Host: Starting the game for 2 minutes...");

        // Start concurrent execution of player threads
        threadA.start();
        threadB.start();

        // Host acts as the timer
        try {
            Thread.sleep(gameDurationMs);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Host: Time is up! Stopping players...");
        
        // Send signal to stop both players
        playerA.stopPlaying();
        playerB.stopPlaying();

        // Wait for threads to cleanly finish their current loop
        try {
            threadA.join();
            threadB.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Tally the results
        int redCount = 0;
        int blueCount = 0;

        for (Ball ball : court) {
            if (ball.getColor() == Ball.Color.RED) redCount++;
            else if (ball.getColor() == Ball.Color.BLUE) blueCount++;
        }

        // Print final output
        System.out.println("\nGame Over");
        System.out.println("Red Balls : " + redCount);
        System.out.println("Blue Balls: " + blueCount);

        if (redCount > blueCount) {
            System.out.println("Winner: Player A");
        } else if (blueCount > redCount) {
            System.out.println("Winner: Player B");
        } else {
            System.out.println("Result: Draw");
        }
    }
}
