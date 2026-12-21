package sorting;

import model.Car;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BubbleSort implements SortingStrategy {
    @Override
    public List<Car> sort(List<Car> source, Comparator<Car> comparator) {
        if (source == null) {
            return new ArrayList<>();
        }

        List<Car> result = new ArrayList<>(source);
        Comparator<Car> activeComparator = comparator != null ? comparator : CarComparators.byAllFields();

        for (int end = result.size() - 1; end > 0; end--) {
            boolean swapped = false;
            for (int index = 0; index < end; index++) {
                Car left = result.get(index);
                Car right = result.get(index + 1);
                if (activeComparator.compare(left, right) > 0) {
                    result.set(index, right);
                    result.set(index + 1, left);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        return result;
    }
}
