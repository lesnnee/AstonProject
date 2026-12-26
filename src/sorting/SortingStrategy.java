package sorting;

import model.Car;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public interface SortingStrategy {

    /**
     * Сортирует коллекцию и возвращает её копию.
     */
    List<Car> sort(List<Car> source, Comparator<Car> comparator);

    /**
     * Сортирует коллекцию по всем трём полям.
     */
    default List<Car> sort(List<Car> source) {
        return sort(source, CarComparators.byAllFields());
    }

    /**
     * Сортирует только автомобили с чётным значением выбранного поля.
     * Автомобили с нечётными значениями остаются на исходных позициях.
     */
    default List<Car> sortEven(
            List<Car> source,
            ToIntFunction<Car> field
    ) {
        if (source == null) {
            return new ArrayList<>();
        }

        if (field == null) {
            throw new IllegalArgumentException(
                    "Поле для сортировки не может быть null."
            );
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

        List<Car> sortedEvenCars = sort(
                evenCars,
                Comparator.comparingInt(field)
        );

        for (int index = 0; index < evenPositions.size(); index++) {
            result.set(
                    evenPositions.get(index),
                    sortedEvenCars.get(index)
            );
        }

        return result;
    }
}