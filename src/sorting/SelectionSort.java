package sorting;

import model.Car;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SelectionSort implements SortingStrategy {
    @Override
    public List<Car> sort(List<Car> source, Comparator<Car> comparator) {
        if (source == null) {
            return new ArrayList<>();
        }

        List<Car> result = new ArrayList<>(source);
        Comparator<Car> activeComparator = comparator != null ? comparator : CarComparators.byAllFields();

        for (int first = 0; first < result.size() - 1; first++) {
            int minimum = first;
            for (int index = first + 1; index < result.size(); index++) {
                if (activeComparator.compare(result.get(index), result.get(minimum)) < 0) {
                    minimum = index;
                }
            }

            if (minimum != first) {
                Car firstCar = result.get(first);
                result.set(first, result.get(minimum));
                result.set(minimum, firstCar);
            }
        }

        return result;
    }
}
