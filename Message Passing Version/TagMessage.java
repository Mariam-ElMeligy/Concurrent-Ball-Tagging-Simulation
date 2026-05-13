// -----------------------------------------------------------
// The Message Structure
// -----------------------------------------------------------
class TagMessage {
    public final int ballIndex;
    public final Ball.Color teamColor;

    public TagMessage(int ballIndex, Ball.Color teamColor) {
        this.ballIndex = ballIndex;
        this.teamColor = teamColor;
    }
}