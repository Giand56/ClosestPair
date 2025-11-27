package closest_pairs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * models a field for the points to be in
 *
 */
public class Field {

    private List<Point> list = new ArrayList<Point>();
    protected double minDistance;
    private IdentDistPairs identDistPairs;
    private List<Point> sortedListY;
    private final double EPSILON = 0.000001;

    /**
     * constructs a new point with the given arguments
     *
     * @param list passes the list of Points
     * @param sortedListY passes the same list, but sorted by Y
     */
    public Field(List<Point> list, List<Point> sortedListY) {
        this.list = list;
        this.sortedListY = sortedListY;
    }

    /**
     * returns the current list of points
     *
     * @return list of points
     */
    public List<Point> getList() {
        return list;
    }

    /**
     * returns the current list of points, sorted by Y
     *
     * @return list of points sorted by Y
     */
    public List<Point> getSortedListY() {
        return sortedListY;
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
        Point point = new Point(x, y);
        for (Point p : list) {
            if (p.equals(point)) {
                point = p;
            }
        }
        list.remove(point);
        return true;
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

    /**
     * calculates the pairs with the shortest distance in the field
     *
     * @return returns an IdentDistPairs, that contains the pairs with the
     *         shortest distances in the field and the distance itself.
     */
    public IdentDistPairs getMinDistance() {
        //sort one list by X and one by Y
        Collections.sort(list);
        Comparator<Point> pointComparatorY = Comparator
                .comparingInt(Point::getY)
                .thenComparingInt(Point::getX);
        sortedListY = new ArrayList<Point>(list);
        Collections.sort(sortedListY, pointComparatorY);

        //start the recursion
        this.getMinDistanceRec();
        return identDistPairs;
    }

    /**
     * recursive part of the calculation, splits the field in multiple fields
     * and calculates the smallest distance of those fields.Additionally, it
     * gets the minDistance of the pairs in between the fields. Then it compares
     * them to each other and finally sets the minDistance of the main field
     * as well as the IdentDistPairs, which contains the Pairs with the shortest
     * distance.
     *
     */
    private void getMinDistanceRec() {
        int listSize = list.size();
        int halfListSize = listSize/2;
        boolean listSmallEnough = listSize <= 3;

        //Base case for the recursion
        if (listSmallEnough) {
            bruteForce(listSize);
        }

        //recursion, so the divide step
        else {
            //creates new subfields
            List<Point> subListLeft
                    = new ArrayList<>(list.subList(0, halfListSize));
            List<Point> subListRight
                    = new ArrayList<>(list.subList(halfListSize, listSize));

            //splits the sortedYList into the left and right list sorted by Y
            List<Point> subListLeftY = new ArrayList<>();
            List<Point> subListRightY = new ArrayList<>();
            Point medianPoint = list.get(halfListSize);
            splitYSortedList(medianPoint, subListRightY, subListLeftY);

            //calls the recursion in the subfields
            Field field1 = new Field(subListLeft, subListLeftY);
            Field field2 = new Field(subListRight, subListRightY);
            field1.getMinDistanceRec();
            field2.getMinDistanceRec();

            //conquer step
            conquer(field1, field2);
        }
    }

    /**
     * method for the conquer step, gets the minIdentDistPairs from the two
     * subfields and sets it as the current. Also checks if the there are pairs
     * with a shorter distance in between the two fields and if so sets
     * the current IdentDistPairs as those. If there are only pairs with the
     * same distance, it adds those to the IdentDistPairs.
     *
     * @param field1 left subfield
     * @param field2 right subfield
     */
    private void conquer(Field field1, Field field2) {
        //gets the medianPoint
        Point rightPoint = field2.list.getFirst();
        int rightX = rightPoint.getX();

        //sets the minIdentDistPairs as the minimum of the subfields
        setMinIdentDistPairs(field1, field2);

        //checks for Pairs with smaller distance in between the fields
        Seperator sep = new Seperator(rightX, field1, field2, sortedListY);
        IdentDistPairs sepIdentDistPairs = sep.getMinSepDist(minDistance);
        CompareSeparatorDistance(sepIdentDistPairs);
    }

    /**
     * compares the minDistance of the Separator to the current one of the field
     * and either replaces it, if the Separator has a smaller minDistance,
     * adds it, if the minDistances are the same or does nothing if the
     * Separator minDistance is smaller than the one of the field
     *
     * @param sepIdentDistPairs passes the IdentDistPairs that is to compare
     */
    private void CompareSeparatorDistance(IdentDistPairs sepIdentDistPairs) {
        if (sepIdentDistPairs != null) {
            double sepDistance = sepIdentDistPairs.getDistance();
            if (sepDistance < minDistance) {
                identDistPairs = sepIdentDistPairs;
            } else if (Math.abs(sepDistance - minDistance) < EPSILON) {
                identDistPairs.combine(sepIdentDistPairs);
            }
        }
    }

    /**
     * splits the current sortedListY by their X-Coordinate and puts them into
     * the given right and left list, which are automatically sorted by Y
     *
     * @param medianPoint passes the Point that splits the 2 lists
     * @param subListRightY passes the right list that is to be filled
     * @param subListLeftY passes the left list that is to be filled
     */
    private void splitYSortedList (Point medianPoint,
                                      List<Point> subListRightY,
                                      List<Point> subListLeftY) {
        int medianX = medianPoint.getX();
        int medianY = medianPoint.getY();

        //adds each point to the correct list
        for (Point p : sortedListY) {
            boolean equalX = p.getX() == medianX;
            if (p.getX() < medianX || equalX && p.getY() < medianY) {
                subListLeftY.add(p);
            }
            else {
                subListRightY.add(p);
            }
        }
    }

    /**
     * gets the smallest distance of the current field for listSize <= 3 and
     * sets the identDistPairs
     *
     * @param listSize passes the listSize to get into the right case
     */
    private void bruteForce (int listSize) {
        if (listSize == 2) {
            minDistance = getMinDistance2();
        }
        else {
            minDistance = getMinDistance3();
        }
    }

    /**
     * compares the identDistPairs of the given field and either sets the
     * identDistPairs of the current field, if one minDistance is greater
     * or sets the combined identDistPairs as the current if the minDistances
     * are the same
     *
     * @param field1 passes the left field
     * @param field2 passes the right field
     */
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

    /**
     * gets the minDistance if the field contains 3 points and sets the
     * identDistPairs
     *
     * @return returns the minDistance
     */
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

        if (Math.abs(distance1 - minDistance) < EPSILON) {
            identDistPairs.addPair(pair1);
        }
        if (Math.abs(distance2 - minDistance) < EPSILON) {
            identDistPairs.addPair(pair2);
        }
        if (Math.abs(distance3 - minDistance) < EPSILON){
            identDistPairs.addPair(pair3);
        }

        return minDistance;
    }

    /**
     * gets the minDistance if the field contains 2 points and sets the
     * identDistPairs
     *
     * @return returns the minDistance
     */
    private double getMinDistance2() {
        Point p1 = list.get(0);
        Point p2 = list.get(1);
        Pair pair = new Pair(p1, p2);
        minDistance = pair.getDistance();

        identDistPairs = new IdentDistPairs(minDistance, pair);

        return minDistance;
    }
}
