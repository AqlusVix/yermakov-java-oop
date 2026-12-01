package generics;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class GenericMethods {
    public static <T, P> List<P> map(List<T> values, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T value : values) {
            result.add(function.apply(value));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> values, Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T value : values) {
            if (condition.test(value)) result.add(value);
        }
        return result;
    }

    public static <T> T reduce(List<T> values, T initial, BinaryOperator<T> combination) {
        T result = Objects.requireNonNull(initial);
        for (T value : values) {
            result = Objects.requireNonNull(combination.apply(result, value));
        }
        return result;
    }

    public static <T, P extends Collection<?>> P collect(
            List<T> values, Supplier<P> creation, BiConsumer<P, T> addition) {
        P result = creation.get();
        for (T value : values) {
            addition.accept(result, value);
        }
        return result;
    }
}
