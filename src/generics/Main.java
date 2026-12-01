package generics;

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
    }

    private static void printTaken(Box<Integer> box) {
        System.out.println("Из коробки: " + box.take());
    }

    private static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println("Из хранилища: " + storage.getOrElse(alternative));
    }
}
