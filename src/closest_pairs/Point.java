package closest_pairs;

/**
 * models the points for the field
 */
public class Point implements Comparable<Point> {

    private int x;
    private int y;
    private boolean fromLeft = false;

    /**
     * Constructor for Point, sets the x and y value
     *
     * @param x passes the x value
     * @param y passes the y value
     */
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * checks if the point is from the left subfield
     *
     * @return true if the points is from left subfield
     */
    public boolean getFromLeft() {
        return fromLeft;
    }

    /**
     * sets if the point is from the left subfield
     *
     * @param fromLeft passes if the point is on the left or the right subfield
     */
    public void setFromLeft(boolean fromLeft) {
        this.fromLeft = fromLeft;
    }

    /**
     * getter method for x
     *
     * @return returns the value of x
     */
    public int getX() {
        return x;
    }

    /**
     * getter method for y
     *
     * @return returns the value of y
     */
    public int getY() {
        return y;
    }

    /**
     * compares this point to the passed point first by the value x and then
     * by the value y
     *
     * @param p the object to be compared.
     * @return returns a number < 0 if this < p and a number > 0 if this > p
     */
    public int compareTo(Point p) {
        int difference = this.x - p.x;
        if (difference == 0) {
            difference = this.y - p.y;
        }
        return difference;
    }

    /**
     * checks if the passed point p is equal to this point
     *
     * @param p passes the object to be compared
     * @return returns true if equal
     */
    public boolean equals(Point p) {
        boolean isEqual;
        if (this.compareTo(p) == 0) {
            isEqual = true;
        } else {
            isEqual = false;
        }
        return isEqual;
    }

    /**
     * creates a String representation of this point
     *
     * @return returns the String representation
     */
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
