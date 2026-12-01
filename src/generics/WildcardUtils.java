package generics;

import geometry.Line;
import geometry.Point;
import geometry.Point3D;
import java.util.List;

public class WildcardUtils {
    public static void moveStart(Line<? extends Point> line) {
        moveTypedStart(line);
    }

    private static <T extends Point> void moveTypedStart(Line<T> line) {
        T start = line.getStart();
        start.setX(start.getX() >= 0 ? start.getX() + 10 : start.getX() - 10);
        line.setStart(start);
    }

    public static double max(List<? extends Box<? extends Number>> boxes) {
        if (boxes.isEmpty()) throw new IllegalArgumentException("Нет коробок");
        double result = Double.NEGATIVE_INFINITY;
        for (Box<? extends Number> box : boxes) {
            if (!box.isFilled()) throw new IllegalArgumentException("Коробка пуста");
            result = Math.max(result, box.peek().doubleValue());
        }
        return result;
    }

    public static void putPoint(Box<? super Point3D> box) {
        box.put(new Point3D(1, 2, 3));
    }

    public static void fillNumbers(List<? super Integer> numbers) {
        for (int i = 1; i <= 100; i++) {
            numbers.add(i);
        }
    }
}
