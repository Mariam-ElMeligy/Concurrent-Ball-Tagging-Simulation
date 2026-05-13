// -----------------------------------------------------
// The Ball Object (No "synchronized" locks needed!)
// -----------------------------------------------------
class Ball {
    public enum Color { WHITE, RED, BLUE }
    private Color color;

    public Ball() {
        this.color = Color.WHITE;     
    }

    public boolean tagBall(Color newColor) {
        if (this.color == Color.WHITE) {
            this.color = newColor;
            return true;
        }
        return false;
    }

    public Color getColor() { 
        return this.color; 
    }
}

