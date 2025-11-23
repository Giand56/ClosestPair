package closest_pairs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Seperator {

    int x;
    Pair pair;
    Field fieldLeft;
    Field fieldRight;
    double minDistance;
    IdentDistPairs identDistPairs;

    public Seperator(int x, Field fieldLeft, Field fieldRight) {
        this.x = x;
        this.fieldLeft = fieldLeft;
        this.fieldRight = fieldRight;
        minDistance = Math.min(fieldLeft.minDistance, fieldRight.minDistance);
    }

    public IdentDistPairs getMinSepDist(double minDistance) {
        this.minDistance = minDistance;
        List<Point> pointsOnStrip;
        List<Point> leftList = fieldLeft.getList();
        for (Point p : leftList) {
            p.setFromLeft(true);
        }
        List<Point> rightList = fieldRight.getList();
        for (Point p : rightList) {
            p.setFromLeft(false);
        }
        List<Point> allPoints = new ArrayList<>();
        allPoints.addAll(leftList);
        allPoints.addAll(rightList);

        pointsOnStrip = getPointsInStrip(allPoints);
        getMinDistanceStrip(pointsOnStrip);

        return identDistPairs;

    }

    public List<Point> getPointsInStrip(List<Point> allPoints) {
        List<Point> strip = new ArrayList<>();

        for (Point p : allPoints) {
            if (Math.abs(p.getX() - x) <= minDistance) {
                strip.add(p);
            }
        }
        return strip;
    }

    private boolean getMinDistanceStrip(List<Point> stripPoints) {
        PointComparatorY pointcomparatorY = new PointComparatorY();
        List<Point> sortedY = stripPoints;
        Collections.sort(sortedY, pointcomparatorY);

        for (int i = 0; i < sortedY.size(); i++) {
            Point p = sortedY.get(i);
            for (int j = i + 1; j < sortedY.size() && j <= i + 7; j++) {
                Point compPoint = sortedY.get(j);


                if (Math.abs(compPoint.getY() - p.getY()) > minDistance) {
                    break;
                }

                Pair pair = new Pair(p, compPoint);
                double distance = pair.getDistance();
                double difference = Math.abs(distance - minDistance);
                boolean fromDifferentFields
                        = p.getFromLeft() != compPoint.getFromLeft();

                if (distance < minDistance && fromDifferentFields) {
                    minDistance = distance;
                    identDistPairs = new IdentDistPairs(minDistance, pair);
                } else if (difference < 1e-9 && fromDifferentFields) {
                    if (identDistPairs == null) {
                        identDistPairs = new IdentDistPairs(minDistance, pair);
                    } else {
                        identDistPairs.addPair(pair);
                    }
                }
            }
        }
        if (identDistPairs == null) {
            return false;
        }
        else return true;

    }


}
