// ----------------------------------------
// 3. The Player (Sender)
// ----------------------------------------
import java.util.Random;
import java.util.concurrent.BlockingQueue;

class MessagePlayer implements Runnable {
    private String playerName;
    private Ball.Color teamColor;
    private int totalBalls;
    private BlockingQueue<TagMessage> mailbox;  // shared message queue
    private volatile boolean running = true;
    private Random random;

    public MessagePlayer(String playerName, Ball.Color teamColor, int totalBalls, BlockingQueue<TagMessage> mailbox) {
        this.playerName = playerName;
        this.teamColor = teamColor;
        this.totalBalls = totalBalls;
        this.mailbox = mailbox;
        this.random = new Random();
    }

    // Signal to stop playing
    public void stopPlaying() { 
        this.running = false; 
    }

    // Player behaviour
    @Override
    public void run() {
        while (running) {
            int targetIndex = random.nextInt(totalBalls);
            TagMessage message = new TagMessage(targetIndex, teamColor);

            // Send the message to the Host
            try {
                mailbox.put(message);
                Thread.sleep(1);     // simulate effort
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
