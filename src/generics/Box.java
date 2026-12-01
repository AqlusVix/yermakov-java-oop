package generics;

public class Box<T> {
    private T value;

    public void put(T value) {
        if (isFilled()) {
            throw new IllegalStateException("Коробка уже заполнена");
        }
        this.value = value;
    }

    public T take() {
        T result = value;
        value = null;
        return result;
    }

    public T peek() {
        return value;
    }

    public boolean isFilled() {
        return value != null;
    }
}
