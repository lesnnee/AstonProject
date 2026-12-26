package service;

import input.InputManager;
import model.Car;
import sorting.SortingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public class CarService {

    private final InputManager inputManager;

    public CarService() {
        this.inputManager = new InputManager();
    }

    public List<Car> getCars(int count) {
        return inputManager.fill(count);
    }

    public List<Car> sortCars(
            List<Car> cars,
            SortingStrategy sortingStrategy,
            Comparator<Car> comparator) {

        if (cars == null || sortingStrategy == null || comparator == null) {
            throw new IllegalArgumentException("Аргументы не могут быть null.");
        }

        return sortingStrategy.sort(new ArrayList<>(cars), comparator);
    }

    public List<Car> sortEvenCars(
            List<Car> cars,
            SortingStrategy sortingStrategy,
            ToIntFunction<Car> field) {

        if (cars == null || sortingStrategy == null || field == null) {
            throw new IllegalArgumentException("Аргументы не могут быть null.");
        }

        return sortingStrategy.sortEven(new ArrayList<>(cars), field);
    }
}