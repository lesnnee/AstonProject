package sorting;

import java.util.List;
import model.Car;

public interface SortingStrategy {
    List<Car> sort(List<Car> source);
}