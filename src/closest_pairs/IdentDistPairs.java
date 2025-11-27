package closest_pairs;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * saves a list of pairs with the same distance as well as the value of the
 * distance
 */
public class IdentDistPairs implements Comparable<IdentDistPairs> {

    private double distance;
    private List<Pair> list = new ArrayList<Pair>();

    /**
     * constructs an IdentDistPairs and sets the given distance
     *
     * @param distance passes the distance
     */
    public IdentDistPairs(double distance) {
        this.distance = distance;
    }

    /**
     * constructs an IdentDistPairs ana sets the given distance as well as
     * adding the first pair that is given
     *
     * @param distance passes the distance
     * @param pair passes the first pair
     */
    public IdentDistPairs(double distance, Pair pair) {
        this.distance = distance;
        this.list.add(pair);
    }

    /**
     * compares the objects by their distance values
     *
     * @param other the object to be compared.
     * @return compare value
     */
    public int compareTo(IdentDistPairs other) {
        return Math.toIntExact(Math.round(this.distance - other.distance));
    }

    /**
     * returns a textual representation of the identDistPairs
     *
     * @return textual representation
     */
    public String toString() {
        //prepares the distance in the right string format
        DecimalFormat df = new DecimalFormat("#.##");
        df.setMinimumFractionDigits(2);
        String distanceString = df.format(distance);

        //appends the prompt to the string as well as the distance
        System.out.println("distance: " + distanceString);
        StringBuilder sb = new StringBuilder();
        sb.append("pairs: ");
        boolean moreThanOnePair = false;

        //appends the points to StringBuilder in the correct order
        Comparator<Pair> comp = Comparator
                .comparing(Pair::getPoint1)
                .thenComparing(Pair::getPoint2);
        Collections.sort(list, comp);
        for (Pair p : list) {
            if (moreThanOnePair) {
                sb.append(", ");
            }
            sb.append(p.toString());
            moreThanOnePair = true;
        }
        return sb.toString();
    }

    /**
     * checks if the distance of the two identDistPairs is equal, returns false
     * if they are not and adds the pairs of the given identDistPairs to the
     * current identDistPairs if they're distances are equal.
     *
     * @param identDistPairs passes the identDistPairs to be combined
     * @return true if equal distances and false if not equal
     */
    public boolean combine(IdentDistPairs identDistPairs) {
        if (identDistPairs != null) {
            double compDistance = identDistPairs.getDistance();
            if (Math.abs(compDistance - distance) < Field.EPSILON) {
                list.addAll(identDistPairs.getPairs());
                return true;
            }
        }
        return false;
    }

    /**
     * adds the given pair to the identDistPairs
     *
     * @param p passes the point that is to be added
     */
    public void addPair(Pair p) {
        if (!list.contains(p)) {
            list.add(p);
        }
    }

    /**
     * getter method for distance
     *
     * @return distance value
     */
    public double getDistance() {
        return distance;
    }

    /**
     * getter method for the pairs
     *
     * @return list of pairs
     */
    public List<Pair> getPairs() {
        return list;
    }


}
