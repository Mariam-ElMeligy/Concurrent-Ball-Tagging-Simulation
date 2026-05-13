// -------------------------------------
// The Host (Receiver and Manager)
// --------------------------------------
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class MessagePassingGame {
    public static void main(String[] args) {
        int numberOfBalls = 1000;
        long gameDurationMs = 120 * 1000;

        // The Shared Mailbox -> a thread-safe queue holding up to 5000 messages at a time
        BlockingQueue<TagMessage> mailbox = new ArrayBlockingQueue<>(5000);

        // Host owns the court execlusively
        Ball[] court = new Ball[numberOfBalls];
        for (int i = 0; i < numberOfBalls; i++) {
            court[i] = new Ball();
        }

        // Initialize players (we send the mailbox, not the array of balls)
        MessagePlayer playerA = new MessagePlayer("Player A", Ball.Color.RED, numberOfBalls, mailbox);
        MessagePlayer playerB = new MessagePlayer("Player B", Ball.Color.BLUE, numberOfBalls, mailbox);

        Thread threadA = new Thread(playerA);
        Thread threadB = new Thread(playerB);

        System.out.println("Host: Starting game via Message Passing...");
        // Start concurrent execution of player threads
        threadA.start();
        threadB.start();

        long startTime = System.currentTimeMillis();
        
        // Host reads messages until time is up
        while (System.currentTimeMillis() - startTime < gameDurationMs) {
            try {
                // poll() waits up to 10ms for a message. If nothing arrives, it returns null and loops back.
                TagMessage msg = mailbox.poll(10, TimeUnit.MILLISECONDS);
                
                if (msg != null) {
                    // Host processes each tag request sequentially
                    court[msg.ballIndex].tagBall(msg.teamColor);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Host: Time is up! Stopping players...");

        playerA.stopPlaying();
        playerB.stopPlaying();

        // Tally results
        int redCount = 0;
        int blueCount = 0;

        for (Ball ball : court) {
            if (ball.getColor() == Ball.Color.RED) redCount++;
            else if (ball.getColor() == Ball.Color.BLUE) blueCount++;
        }

        System.out.println("\nGame Over (Message Passing)");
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
