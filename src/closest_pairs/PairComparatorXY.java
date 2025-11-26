package closest_pairs;

import java.util.Comparator;

/**
 * comparator for the pairs, compares by the coordinates, and not by distance
 *
 */
public class PairComparatorXY implements Comparator<Pair> {


    /**
     * compares the pairs by their coordinates
     *
     * @param pair1 the first object to be compared.
     * @param pair2 the second object to be compared.
     * @return compare value
     */
    public int compare(Pair pair1, Pair pair2) {
        Point pointPair11 = pair1.getPoint1();
        Point pointPair21 = pair2.getPoint1();

        Point pointPair12 = pair1.getPoint2();
        Point pointPair22 = pair2.getPoint2();

        int compareValue = pointPair11.compareTo(pointPair21);

        if (compareValue == 0) {
            compareValue = pointPair12.compareTo(pointPair22);
        }

        return compareValue;
    }
}