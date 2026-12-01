package geometry;

public class Line<T extends Point> implements LengthMeasurable, Cloneable {
    private T start;
    private T end;

    public Line(T start, T end) {
        setStart(start);
        setEnd(end);
    }

    @SuppressWarnings("unchecked")
    private T copy(T point) {
        return (T) point.clone();
    }

    public T getStart() {
        return copy(start);
    }

    public void setStart(T start) {
        this.start = copy(start);
    }

    public T getEnd() {
        return copy(end);
    }

    public void setEnd(T end) {
        this.end = copy(end);
    }

    @Override
    public int getLength() {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        if (start instanceof Point3D first && end instanceof Point3D last) {
            int dz = last.getZ() - first.getZ();
            return (int) Math.round(Math.sqrt((double) dx * dx + (double) dy * dy + (double) dz * dz));
        }
        return (int) Math.round(Math.hypot(dx, dy));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Line<?> line)) return false;
        return start.equals(line.start) && end.equals(line.end)
                || start.equals(line.end) && end.equals(line.start);
    }

    @Override
    public int hashCode() {
        return start.hashCode() + end.hashCode();
    }

    @Override
    public Line<T> clone() {
        try {
            @SuppressWarnings("unchecked")
            Line<T> result = (Line<T>) super.clone();
            result.start = copy(start);
            result.end = copy(end);
            return result;
        } catch (CloneNotSupportedException error) {
            throw new AssertionError(error);
        }
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
