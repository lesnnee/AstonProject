package sorting;

import model.Car;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InsertionSort implements SortingStrategy {

    @Override
    public List<Car> sort(List<Car> list, Comparator<Car> comparator) {
        if (list == null) {
            return new ArrayList<>();
        }

        List<Car> result = new ArrayList<>(list);
        Comparator<Car> activeComparator = (comparator != null)
                ? comparator
                : CarComparators.byAllFields();

        for (int i = 1; i < result.size(); i++) {
            Car current = result.get(i);
            int j = i - 1;

            while (j >= 0 && activeComparator.compare(result.get(j), current) > 0) {
                result.set(j + 1, result.get(j));
                j--;
            }
            result.set(j + 1, current);
        }

        return result;
    }
}
