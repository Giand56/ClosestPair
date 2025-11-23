package closest_pairs;

/**
 * models a pair of two points
 *
 */
public class Pair implements Comparable<Pair> {

    private Point p1;
    private Point p2;

    /**
     * constructs a pair with the two passed points
     *
     * @param p1 first point
     * @param p2 second point
     */
    public Pair(Point p1, Point p2) {
        if (p1.getX() < p2.getX()) {
            this.p1 = p1;
            this.p2 = p2;
        } else if (p1.getX() == p2.getX()) {
            if (p1.getY() < p2.getY()) {
                this.p1 = p1;
                this.p2 = p2;
            }
            else {
                this.p1 = p2;
                this.p2 = p1;
            }
        } else {
            this.p1 = p2;
            this.p2 = p1;
        }
    }

    /**
     * calculates the distance of the two points
     *
     * @return returns the distance
     */
    public double getDistance() {
        double xDistance = Math.abs(p1.getX() - p2.getX());
        double yDistance = Math.abs(p1.getY() - p2.getY());

        return Math.sqrt(Math.pow(xDistance, 2) + Math.pow(yDistance, 2));
    }

    public Point getPoint1 () {
        return p1;
    }

    public Point getPoint2 () {
        return p2;
    }

    /**
     * compares this pair to the other pair by the distance of their points
     *
     * @param other the object to be compared.
     * @return returns a number < 0 if this < p and a number > 0 if this < p
     */
    public int compareTo(Pair other) {
        double diff = this.getDistance() - other.getDistance();

        if (Math.abs(diff) < 1e-9) {
            return 0;
        } else if (diff < 0) {
            return -1;
        } else {
            return 1;
        }
    }
}
