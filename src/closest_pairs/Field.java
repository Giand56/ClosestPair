package closest_pairs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * models a field for the points to be in
 *
 */
public class Field {

    List<Point> list = new ArrayList<Point>();
    double minDistance;
    IdentDistPairs identDistPairs;

    public Field(List<Point> list) {
        this.list = list;
    }

    public List<Point> getList() {
        return list;
    }

    /**
     * checks if the field contains a certain point
     *
     * @param x x value of the point to be checked
     * @param y y value of the point to be checked
     * @return returns true if the point is in the field
     */
    private boolean contains(int x, int y) {
        Point point = new Point(x, y);
        boolean isEqual = false;
        for (Point p : list) {
            if (p.equals(point)) {
                isEqual = true;
                return isEqual;
            }
        }
        return isEqual;
    }

    /**
     * adds a point with the given x and y value to the field
     *
     * @param x x value of the point to be added
     * @param y y value of the point to be added
     * @return returns true if the adding was successful
     */
    public boolean add(int x, int y) {
        Point point = new Point(x,y);
        boolean pointExists = contains(x, y);
        if (pointExists) {
            return false;
        }
        this.list.add(point);
        return true;
    }

    /**
     * removes the point with the given x and y value from the field
     *
     * @param x x value of the point to be removed
     * @param y y value of the point to be removed
     * @return returns true if the removal was successful
     */
    public boolean remove(int x, int y) {
        boolean pointExists = contains(x, y);
        if (!pointExists) {
            return false;
        }
        removeHelper(x, y);
        return true;
    }

    /**
     * help method for remove, removes the point
     *
     * @param x x value of the point to be removed
     * @param y y value of the point to be removed
     */
    public void removeHelper (int x, int y) {
        Point point = new Point(x, y);
        for (Point p : list) {
            if (p.equals(point)) {
                point = p;
            }
        }
        list.remove(point);
    }

    /**
     * creates a textual representation of the field
     *
     * @return returns the textual representation
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Collections.sort(list);
        sb.append("points: ");
        boolean moreThanOne = false;
        for (Point p : list) {
            if (moreThanOne) {
                sb.append(", ");
            }
            sb.append(p.toString());
            moreThanOne = true;
        }
        return sb.toString();
    }

    public IdentDistPairs getMinDistance() {
        Collections.sort(list);
        this.partition();
        return identDistPairs;
    }

    private Field partition() {
        int listSize = list.size();
        int halfListSize = listSize/2;
        boolean listSmallEnough = listSize <= 3;
        if (listSmallEnough) {
            IdentDistPairs identPair;
            if (listSize == 2) {
                minDistance = getMinDistance2();
            }
            else {
                minDistance = getMinDistance3();
            }
        }
        else {
            List<Point> subList1
                    = new ArrayList<>(list.subList(0, halfListSize));
            List<Point> subList2
                    = new ArrayList<>(list.subList(halfListSize, listSize));
            Field field1 = new Field(subList1);
            Field field2 = new Field(subList2);

            field1.partition();
            field2.partition();

            conquer(field1, field2);
        }

        return this;
    }

    private void conquer(Field field1, Field field2) {
        Point leftPoint = field1.list.get(field1.list.size() - 1);
        Point rightPoint = field2.list.get(0);

        int leftX = leftPoint.getX();
        int rightX = rightPoint.getX();

        Seperator seperator
                = new Seperator(leftX, field1, field2);

        setMinIdentDistPairs(field1, field2);

        IdentDistPairs sepIdentDistPairs = seperator.getMinSepDist(minDistance);

        if (sepIdentDistPairs != null) {
            double sepDistance = sepIdentDistPairs.getDistance();
            if (sepDistance < minDistance) {
                identDistPairs = sepIdentDistPairs;
            } else if (Math.abs(sepDistance - minDistance) < 1e-9) {
                identDistPairs.combine(sepIdentDistPairs);
            }
        }
    }

    private void setMinIdentDistPairs (Field field1, Field field2) {
        minDistance = Math.min(field1.minDistance, field2.minDistance);
        boolean equalDistance
                = field1.identDistPairs.combine(field2.identDistPairs);
        if (!equalDistance) {
            if(minDistance == field1.minDistance) {
                identDistPairs = field1.identDistPairs;
            }
            else {
                identDistPairs = field2.identDistPairs;
            }
        }
        else identDistPairs = field1.identDistPairs;
    }

    private double getMinDistance3() {
        Point p1 = list.get(0);
        Point p2 = list.get(1);
        Point p3 = list.get(2);

        Pair pair1 = new Pair(p1, p2);
        Pair pair2 = new Pair(p2, p3);
        Pair pair3 = new Pair(p1, p3);

        double distance1 = pair1.getDistance();
        double distance2 = pair2.getDistance();
        double distance3 = pair3.getDistance();

        double minDistance
                = Math.min(Math.min(distance1, distance2), distance3);

        identDistPairs = new IdentDistPairs(minDistance);

        if (Math.abs(distance1 - minDistance) < 1e-9) {
            identDistPairs.addPair(pair1);
        }
        if (Math.abs(distance2 - minDistance) < 1e-9) {
            identDistPairs.addPair(pair2);
        }
        if (Math.abs(distance3 - minDistance) < 1e-9){
            identDistPairs.addPair(pair3);
        }

        return minDistance;
    }

    private double getMinDistance2() {
        Point p1 = list.get(0);
        Point p2 = list.get(1);
        Pair pair = new Pair(p1, p2);
        minDistance = pair.getDistance();

        identDistPairs = new IdentDistPairs(minDistance, pair);

        return minDistance;
    }
}
