package generics;

import geometry.Line;
import geometry.Point;
import geometry.Point3D;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main() {
        //6.1.1
        Box<Integer> box = new Box<>();
        box.put(3);
        printTaken(box);
        System.out.println("Коробка пуста: " + !box.isFilled());
        //6.1.1

        //6.1.2
        printStorage(new Storage<Integer>(null), 0);
        printStorage(new Storage<>(99), -1);
        printStorage(new Storage<String>(null), "default");
        printStorage(new Storage<>("hello"), "hello world");
        //6.1.2

        //6.1.3
        ComparableEntity<Integer> integerComparison = other -> Integer.compare(5, other);
        System.out.println("Сравнение 5 с 3: " + integerComparison.compare(3));
        //6.1.3

        //6.1.6
        Stack<String> stack = new Stack<>();
        stack.push("первый");
        stack.push("второй");
        System.out.println("Верхушка: " + stack.peek());
        System.out.println("Снято: " + stack.pop());
        System.out.println("Снято: " + stack.pop());
        //6.1.6

        //6.2.1
        Line<Point> flat = new Line<>(new Point(5, 0), new Point(10, 0));
        Line<Point3D> spatial = new Line<>(new Point3D(-7, 0, 1), new Point3D(3, 0, 2));
        WildcardUtils.moveStart(flat);
        WildcardUtils.moveStart(spatial);
        System.out.println("Начало 2D: " + flat.getStart());
        System.out.println("Начало 3D: " + spatial.getStart());
        //6.2.1

        //6.2.2
        Box<Integer> integers = new Box<>();
        Box<Double> doubles = new Box<>();
        integers.put(3);
        doubles.put(7.5);
        System.out.println("Максимум: " + WildcardUtils.max(List.of(integers, doubles)));
        //6.2.2

        //6.2.3
        Box<Point3D> threeDimensional = new Box<>();
        Box<Point> points = new Box<>();
        Box<Object> objects = new Box<>();
        WildcardUtils.putPoint(threeDimensional);
        WildcardUtils.putPoint(points);
        WildcardUtils.putPoint(objects);
        System.out.println("Точки из коробок: " + threeDimensional.take() + ", "
                + points.take() + ", " + objects.take());
        //6.2.3

        //6.2.4
        List<Integer> integerList = new ArrayList<>();
        List<Number> numberList = new ArrayList<>();
        WildcardUtils.fillNumbers(integerList);
        WildcardUtils.fillNumbers(numberList);
        System.out.println("Чисел в списках: " + integerList.size() + ", " + numberList.size());
        //6.2.4
    }

    private static void printTaken(Box<Integer> box) {
        System.out.println("Из коробки: " + box.take());
    }

    private static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println("Из хранилища: " + storage.getOrElse(alternative));
    }
}
