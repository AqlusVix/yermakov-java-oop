package generics;

import geometry.Line;
import geometry.Point;
import geometry.Point3D;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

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

        List<String> words = List.of("qwerty", "asdfg", "zx");
        List<Integer> values = List.of(1, -3, 7);
        List<int[]> arrays = List.of(new int[]{1, 5, 2}, new int[]{-3, -1}, new int[]{7, 4});

        //6.3.1
        System.out.println("Длины строк: " + GenericMethods.map(words, String::length));
        System.out.println("Модули чисел: " + GenericMethods.map(values, Math::abs));
        System.out.println("Максимумы массивов: " + GenericMethods.map(arrays, array -> {
            int maximum = array[0];
            for (int number : array) {
                if (number > maximum) maximum = number;
            }
            return maximum;
        }));
        //6.3.1

        //6.3.2
        System.out.println("Строки длиной от 3: "
                + GenericMethods.filter(words, word -> word.length() >= 3));
        System.out.println("Положительные числа: "
                + GenericMethods.filter(values, number -> number > 0));
        System.out.println("Массивы без положительных чисел: "
                + GenericMethods.filter(arrays, array -> {
                    for (int number : array) {
                        if (number > 0) return false;
                    }
                    return true;
                }).size());
        //6.3.2

        //6.3.3
        System.out.println("Все строки: " + GenericMethods.reduce(words, "", String::concat));
        System.out.println("Сумма чисел: " + GenericMethods.reduce(values, 0, Integer::sum));
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3), List.of(4, 5));
        List<Integer> sizes = GenericMethods.map(nested, List::size);
        System.out.println("Всего элементов: " + GenericMethods.reduce(sizes, 0, Integer::sum));
        System.out.println("Сумма пустого списка: "
                + GenericMethods.reduce(List.<Integer>of(), 0, Integer::sum));
        //6.3.3

        //6.3.4
        List<List<Integer>> bySign = GenericMethods.collect(values,
                () -> new ArrayList<>(List.of(new ArrayList<Integer>(), new ArrayList<Integer>())),
                (groups, number) -> groups.get(number >= 0 ? 0 : 1).add(number));
        System.out.println("По знаку: " + bySign);

        List<String> wordsByLength = List.of("qwerty", "asdfg", "zx", "qw");
        List<List<String>> byLength = GenericMethods.collect(wordsByLength,
                ArrayList::new, (groups, word) -> {
                    for (List<String> group : groups) {
                        if (group.get(0).length() == word.length()) {
                            group.add(word);
                            return;
                        }
                    }
                    List<String> group = new ArrayList<>();
                    group.add(word);
                    groups.add(group);
                });
        System.out.println("По длине: " + byLength);

        Set<String> unique = GenericMethods.collect(
                List.of("qwerty", "asdfg", "qwerty", "qw"),
                LinkedHashSet::new, Set::add);
        System.out.println("Без повторений: " + unique);
        //6.3.4
    }

    private static void printTaken(Box<Integer> box) {
        System.out.println("Из коробки: " + box.take());
    }

    private static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println("Из хранилища: " + storage.getOrElse(alternative));
    }
}
