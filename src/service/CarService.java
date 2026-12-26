package service;

import input.InputManager;
import model.Car;
import sorting.SortingStrategy;
import util.ConsoleUtils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public class CarService {

    private final InputManager inputManager;
    private SortingStrategy sortingStrategy;

    public CarService() {
        this.inputManager = new InputManager();
    }

    public List<Car> getCars(InputManager.InputType type, int count) {
        return inputManager.fill(type, count);
    }

    public void setSortingStrategy(SortingStrategy sortingStrategy) {
        if (sortingStrategy == null) {
            throw new IllegalArgumentException(
                    "Стратегия сортировки не может быть null."
            );
        }

        this.sortingStrategy = sortingStrategy;
    }

    public List<Car> sortCars(List<Car> cars, Comparator<Car> comparator) {
        if (cars == null || comparator == null || sortingStrategy == null) {
            throw new IllegalArgumentException(
                    "Аргументы не могут быть null."
            );
        }

        return sortingStrategy.sort(new ArrayList<>(cars), comparator);
    }

    public List<Car> sortEvenCars(
            List<Car> cars,
            ToIntFunction<Car> field) {

        if (cars == null || field == null || sortingStrategy == null) {
            throw new IllegalArgumentException(
                    "Аргументы не могут быть null."
            );
        }

        return sortingStrategy.sortEven(cars, field);
    }

    public void writeInFile(List<Car> cars, String fileName) {
        if (cars == null || fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException(
                    "Коллекция и имя файла не могут быть null или пустыми."
            );
        }

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(fileName, true))) {

            for (Car car : cars) {
                bw.write(car.toString());
                bw.newLine();
            }

        } catch (IOException exception) {
            ConsoleUtils.printMessage(
                    "Не удалось записать данные в файл: " + exception.getMessage()
            );
        }
    }
}