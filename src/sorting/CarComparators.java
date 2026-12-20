package sorting;

import model.Car;
import java.util.Comparator;

public final class CarComparators {

    private CarComparators() {
    }

    public static Comparator<Car> byPower() {
        return Comparator.comparing(Car::getPower);
    }

    public static Comparator<Car> byModel() {
        return Comparator.comparing(
                Car::getModel,
                Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
        );
    }

    public static Comparator<Car> byYear() {
        return Comparator.comparingInt(Car::getYear);
    }

    public static Comparator<Car> byAllFields() {
        return byYear()
                .thenComparing(byPower())
                .thenComparing(byModel());
    }
}
