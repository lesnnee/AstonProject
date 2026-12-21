package sorting;

import model.Car;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public interface SortingStrategy {
    /**
     * Returns a sorted copy. A null comparator uses year, power, and model, in that order.
     * A null source is treated as an empty list.
     */
    List<Car> sort(List<Car> source, Comparator<Car> comparator);

    default List<Car> sort(List<Car> source) {
        return sort(source, CarComparators.byAllFields());
    }

    /**
     * Sorts cars with even field values in ascending order, preserving the positions of all other cars.
     */
    default List<Car> sortEven(List<Car> source, ToIntFunction<Car> field) {
        if (source == null) {
            return new ArrayList<>();
        }

        List<Car> result = new ArrayList<>(source);
        List<Car> evenCars = new ArrayList<>();
        List<Integer> evenPositions = new ArrayList<>();

        for (int index = 0; index < result.size(); index++) {
            Car car = result.get(index);
            if (field.applyAsInt(car) % 2 == 0) {
                evenCars.add(car);
                evenPositions.add(index);
            }
        }

        List<Car> sortedEvenCars = sort(evenCars, Comparator.comparingInt(field));
        for (int index = 0; index < evenPositions.size(); index++) {
            result.set(evenPositions.get(index), sortedEvenCars.get(index));
        }
        return result;
    }
}
