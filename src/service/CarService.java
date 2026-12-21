package service;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import model.Car;
import sorting.BubbleSort;
import sorting.SortingStrategy;
import sorting.SortingStrategyType;

public class CarService {
    private List<Car> cars;

    public void create(List<Car> cars) {
        this.cars = cars;
    }

    public List<Car> get(SortingStrategyType sortingStrategyType) throws NoSuchAlgorithmException {
        SortingStrategy sortingStrategy = switch (sortingStrategyType) {
            case BubbleSort -> new BubbleSort();
            case SelectionSort -> throw new NoSuchAlgorithmException("Not implemented");
            case InsertionSort -> throw new NoSuchAlgorithmException("Not implemented");
        
            default -> throw new NoSuchAlgorithmException("Not implemented");
        };

        return sortingStrategy.sort(cars);
    }
}
