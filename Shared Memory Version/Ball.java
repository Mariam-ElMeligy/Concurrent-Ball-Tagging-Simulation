// ---------------------------------------------------------
// Shared Data Structure
// ---------------------------------------------------------
class Ball {
    public enum Color { WHITE, RED, BLUE }
    private Color color;

    public Ball() {
        this.color = Color.WHITE;     // all balls initially colored white
    }

    // Synchronized method acts as a mutex/lock 
    // Only ONE thread can execute this method on a specific ball at a time.
    public synchronized boolean tagBall(Color newColor) {
        if (this.color == Color.WHITE) {
            this.color = newColor;
            return true;     // colored successfully 
        }
        return false;        // ball was already colored before
    }

    public Color getColor() {
        return this.color;
    }
}
