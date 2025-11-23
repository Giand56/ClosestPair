package closest_pairs;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * saves a list of pairs with the same distance
 *
 */
public class IdentDistPairs implements Comparable<IdentDistPairs>{

    private double distance;
    List<Pair> list = new ArrayList<Pair>();


    public IdentDistPairs (double distance) {
        this.distance = distance;
    }

    public IdentDistPairs (double distance, Pair pair) {
        this.distance = distance;
        this.list.add(pair);
    }

    /**
     * compares the objects by their distance values
     *
     * @param other the object to be compared.
     * @return
     */
    public int compareTo(IdentDistPairs other) {
        return Math.toIntExact(Math.round(this.distance - other.distance));
    }

    public String toString() {
        DecimalFormat df = new DecimalFormat("#.##");
        df.setMinimumFractionDigits(2);
        String distanceString = df.format(distance);
        System.out.println("distance: " + distanceString);
        StringBuilder sb = new StringBuilder();
        sb.append("pairs: ");
        boolean moreThanOnePair = false;

        PairComparatorXY pcXY = new PairComparatorXY();
        Collections.sort(list, pcXY);
        for (Pair p : list) {
            Point p1 = p.getPoint1();
            Point p2 = p.getPoint2();
            if (moreThanOnePair) {
                sb.append(", ");
            }
            sb.append("(" + p1.getX() + ", " + p1.getY() +
                    ") - (" + p2.getX() + ", " + p2.getY()+ ")");
            moreThanOnePair = true;
        }
        return sb.toString();
    }

    public boolean combine (IdentDistPairs identDistPairs) {
        if (identDistPairs != null) {
            if (Math.abs(identDistPairs.getDistance() - distance) < 1e-9) {
                list.addAll(identDistPairs.getPairs());
                return true;
            }
        }
        return false;
    }

    public void addPair (Pair p) {
        if (!list.contains(p)) {
            list.add(p);
        }
    }

    /**
     * getter method for distance
     *
     * @return returns the distance value
     */
    public double getDistance() {
        return distance;
    }

    public List<Pair> getPairs() {
        return list;
    }


}
