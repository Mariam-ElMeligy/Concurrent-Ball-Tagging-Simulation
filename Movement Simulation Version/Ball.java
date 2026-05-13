// ----------------------------------------
// 1. Updated Ball with Coordinates
// ----------------------------------------
public class Ball {
    public enum Color { WHITE, RED, BLUE }
    private Color color = Color.WHITE;
    private final int x;
    private final int y;

    // Track ball location
    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public synchronized boolean tagBall(Color newColor) {
        if (this.color == Color.WHITE) {
            this.color = newColor;
            return true;
        }
        return false;
    }

    public Color getColor() {
        return this.color; 
    }

    public int getX() { 
        return x; 
    }

    public int getY() { 
        return y; 
    }
}
