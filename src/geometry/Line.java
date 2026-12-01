package geometry;

public class Line implements LengthMeasurable, Cloneable {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        setStart(start);
        setEnd(end);
    }

    public Line(int x1, int y1, int x2, int y2){
        this(new Point(x1, y1), new Point(x2, y2));
    }

    public Point getStart() {
        return new Point(start.getX(), start.getY());
    }

    public void setStart(Point start) {
        this.start = new Point(start.getX(), start.getY());
    }

    public void setStart(int x1, int y1){
        this.start = new Point(x1, y1);
    }

    public Point getEnd() {
        return new Point(end.getX(), end.getY());
    }

    public void setEnd(Point end) {
        this.end = new Point(end.getX(), end.getY());
    }

    public void setEnd(int x1, int y1){
        this.end = new Point(x1, y1);
    }

    @Override
    public int getLength() {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        return (int) Math.round(Math.hypot(dx, dy));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Line line)) return false;
        return start.equals(line.start) && end.equals(line.end)
                || start.equals(line.end) && end.equals(line.start);
    }

    @Override
    public int hashCode() {
        return start.hashCode() + end.hashCode();
    }

    @Override
    public Line clone() {
        try {
            Line copy = (Line) super.clone();
            copy.start = start.clone();
            copy.end = end.clone();
            return copy;
        } catch (CloneNotSupportedException error) {
            throw new AssertionError(error);
        }
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
