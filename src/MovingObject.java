import javafx.scene.image.ImageView;

public abstract class MovingObject extends ImageView {
    private double direction;
    private double speed;

    private long moveInterval;
    private long prevMove;

    // private int craftDisplayed = 0;
    private double maxSpeed;

    private double parentWidth;
    private double parentHeight;

    public MovingObject() {
        direction = 180;
        double speed = 8.0;

        moveInterval = 0;
        prevMove = 0;

        // private int craftDisplayed = 0;
        //maxSpeed = 5;

        parentWidth = 0;
        parentHeight = 0;

    }

    public boolean isTimeToMove(long now) {
        return (now - prevMove) >= moveInterval;
    }

    /**
     * @return the parentWidth
     */
    public final double getParentWidth() {
        return parentWidth;
    }

    /**
     * @param parentWidth the parentWidth to set
     */
    public final void setParentWidth(double parentWidth) {
        this.parentWidth = parentWidth;
    }

    /**
     * @return the parentHeight
     */
    public final double getParentHeight() {
        return parentHeight;
    }

    /**
     * @param parentHeight the parentHeight to set
     */
    public final void setParentHeight(double parentHeight) {
        this.parentHeight = parentHeight;
    }

    /**
     * @return the direction
     */
    public double getDirection() {
        return direction;
    }

    /**
     * @param direction the direction to set
     */
    public void setDirection(double direction) {
        this.direction = direction;
    }

    /**
     * @return the speed
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * @param speed the speed to set
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }


    public abstract void move();



    /**
     * @return the prevMove
     */
    public long getPrevMove() {
        return prevMove;
    }

    /**
     * @param prevMove the prevMove to set
     */
    public void setPrevMove(long prevMove) {
        this.prevMove = prevMove;
    }

    /**
     * @return the moveInterval
     */
    public long getMoveInterval() {
        return moveInterval;
    }

    /**
     * @param moveInterval the moveInterval to set
     */
    public void setMoveInterval(long moveInterval) {
        this.moveInterval = moveInterval;
    }
}
