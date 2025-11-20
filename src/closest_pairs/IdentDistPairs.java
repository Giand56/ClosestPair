package closest_pairs;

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

    public boolean combine (IdentDistPairs identDistPairs) {
        if (identDistPairs.getDistance() == distance) {
            list.addAll(identDistPairs.getPairs());
            return true;
        }
        else return false;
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
