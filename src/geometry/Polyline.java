package geometry;

import java.util.ArrayList;
import java.util.List;

public class Polyline implements LengthMeasurable {
    private List<Point> points;

    public Polyline() {
        this(new ArrayList<>());
    }

    public Polyline(List<Point> points) {
        this.points = new ArrayList<>(points);
    }

    public List<Point> getPoints() {
        return points;
    }

    public void setPoints(List<Point> points) {
        this.points = new ArrayList<>(points);
    }

    public void addPoints(Point... newPoints) {
        for (Point point : newPoints) {
            points.add(point);
        }
    }

    @Override
    public int getLength() {
        int length = 0;
        for (int i = 1; i < points.size(); i++) {
            length += new Line<>(points.get(i - 1), points.get(i)).getLength();
        }
        return length;
    }

    private List<Point> path() {
        List<Point> path = new ArrayList<>(points);
        if (this instanceof ClosedPolyline && path.size() > 1
                && !path.get(0).equals(path.get(path.size() - 1))) {
            path.add(path.get(0));
        }
        return path;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Polyline line)) return false;
        List<Point> first = path();
        List<Point> second = line.path();
        if (first.size() != second.size()) return false;
        int size = first.size();
        if (size == 0) return true;
        boolean closed = size > 1 && first.get(0).equals(first.get(size - 1));
        if (closed != (size > 1 && second.get(0).equals(second.get(size - 1)))) return false;
        int positions = closed ? size - 1 : 1;
        for (int shift = 0; shift < positions; shift++) {
            boolean forward = true;
            boolean backward = true;
            for (int i = 0; i < size; i++) {
                int forwardIndex = closed ? (shift + i) % positions : i;
                int backwardIndex = closed ? (shift - i + positions) % positions : size - 1 - i;
                if (!first.get(i).equals(second.get(forwardIndex))) forward = false;
                if (!first.get(i).equals(second.get(backwardIndex))) backward = false;
            }
            if (forward || backward) return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        List<Point> path = path();
        if (path.size() == 1) return path.get(0).hashCode();
        int hash = path.size();
        for (int i = 1; i < path.size(); i++) {
            hash += path.get(i - 1).hashCode() + path.get(i).hashCode();
        }
        return hash;
    }

    @Override
    public String toString() {
        return "Линия " + points;
    }
}
