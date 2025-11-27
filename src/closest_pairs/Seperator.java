package closest_pairs;

import java.util.ArrayList;
import java.util.List;

/**
 * models the separator that separates the two subfields
 */
public class Seperator {

    private int x;
    private Field fieldLeft;
    private Field fieldRight;
    private double minDistance;
    private IdentDistPairs identDistPairs;
    private final double EPSILON = 0.000001;
    private List<Point> allPointsY;

    /**
     * constructs a separator with the given X-coordinate and the two subfields
     * as well as all the points from the two subfields sorted by Y
     *
     * @param x          passes the X-coordinate
     * @param fieldLeft  passes the left field
     * @param fieldRight passes the right field
     * @param allPointsY passes the list of Points sorted by Y
     */
    public Seperator(int x, Field fieldLeft, Field fieldRight,
                     List<Point> allPointsY) {
        this.x = x;
        this.fieldLeft = fieldLeft;
        this.fieldRight = fieldRight;
        minDistance = Math.min(fieldLeft.minDistance, fieldRight.minDistance);
        this.allPointsY = allPointsY;
    }

    /**
     * gets the identDistPairs from the separator, so the pairs that in between
     * the fields and returns it if the minDistance is smaller than the given
     * one
     *
     * @param minDistance passes the distance that is to be compared
     * @return identDistPairs with the shortest minDistance
     */
    public IdentDistPairs getMinSepDist(double minDistance) {
        //tells the points if they are from the left or from the right field
        this.minDistance = minDistance;
        List<Point> pointsOnStripSortedY;
        List<Point> leftListSortedY = fieldLeft.getSortedListY();
        for (Point p : leftListSortedY) {
            p.setFromLeft(true);
        }
        List<Point> rightListSortedY = fieldRight.getSortedListY();
        for (Point p : rightListSortedY) {
            p.setFromLeft(false);
        }

        //gets the strip points and calculates pairs with the shortest distance
        pointsOnStripSortedY = getPointsOnStrip(allPointsY);
        getMinDistanceStrip(pointsOnStripSortedY);

        return identDistPairs;

    }

    /**
     * gets all the points on the strip, meaning the points with a shorter
     * distance to the X-coordinate of the separator, than the current
     * minDistance
     *
     * @param allPointsY passes the list of points
     * @return points on the strip as a list
     */
    private List<Point> getPointsOnStrip(List<Point> allPointsY) {
        List<Point> strip = new ArrayList<>();

        for (Point p : allPointsY) {
            if (Math.abs(p.getX() - x) <= minDistance) {
                strip.add(p);
            }
        }
        return strip;
    }

    /**
     * calculates the pairs with the shortest distance on the strip and sets
     * those as the current identDistPairs
     *
     * @param stripPointsY passes the points on the strip
     */
    private void getMinDistanceStrip(List<Point> stripPointsY) {
        //Iterates through every point on the strip
        for (int i = 0; i < stripPointsY.size(); i++) {
            Point p = stripPointsY.get(i);
            //checks the next 7 points
            for (int j = i + 1; j < stripPointsY.size() && j <= i + 7; j++) {
                Point compPoint = stripPointsY.get(j);

                //breaks if the distance is greater than the current minDistance
                if (Math.abs(compPoint.getY() - p.getY()) > minDistance) {
                    break;
                }

                //checks if the two points are from different fields
                Pair pair = new Pair(p, compPoint);
                double distance = pair.getDistance();
                double difference = Math.abs(distance - minDistance);
                boolean fromDifferentFields
                        = p.getFromLeft() != compPoint.getFromLeft();

                //sets the identDistPairs of the separator
                if (distance < minDistance && fromDifferentFields) {
                    minDistance = distance;
                    identDistPairs = new IdentDistPairs(minDistance, pair);
                } else if (difference < EPSILON && fromDifferentFields) {
                    if (identDistPairs == null) {
                        identDistPairs = new IdentDistPairs(minDistance, pair);
                    } else {
                        identDistPairs.addPair(pair);
                    }
                }
            }
        }

    }
}
