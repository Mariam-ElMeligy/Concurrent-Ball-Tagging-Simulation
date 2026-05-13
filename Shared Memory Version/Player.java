// ---------------------------------------------------------
// Code A & B - The Player Thread
// ---------------------------------------------------------
import java.util.Random;

class Player implements Runnable {
    private String playerName;
    private Ball.Color teamColor;
    private Ball[] court;
    private volatile boolean running = true;  // ensure visibility across threads
    private Random random;  // randomly choose balls

    public Player(String playerName, Ball.Color teamColor, Ball[] court) {
        this.playerName = playerName;
        this.teamColor = teamColor;
        this.court = court;
        this.random = new Random();
    }

    // Host's signal when the timer is up
    public void stopPlaying() {
        this.running = false;
    }

    // Thread Execution
    @Override
    public void run() {
        int n = court.length;
        // Main game behaviour loop
        while (running) {
            // Attempt to select a balls from the court
            int targetIndex = random.nextInt(n);   
            Ball targetBall = court[targetIndex];

            // Attempt to color it (synchronization handles race conditions)
            targetBall.tagBall(teamColor);

            // Tiny sleep to simulate movement/effort
            try {
                Thread.sleep(1); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
