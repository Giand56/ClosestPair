package closest_pairs;

import java.util.Comparator;


/**
 * comperator for the Points, compares by y first
 *
 */
public class PointComparatorY implements Comparator<Point> {

    /**
     * compares this point to the passed point first by the value y and then
     * by the value x
     *
     * @param p1 the first object to be compared.
     * @param p2 the second object to be compared.
     * @return compare value
     */
    public int compare(Point p1, Point p2) {
        int difference = p1.getY() - p2.getY();
        if (difference == 0) {
            difference = p1.getX() - p2.getX();
        }
        return difference;
    }
}
