package app;

import input.InputManager;
import model.Car;
import service.CarOccurrenceCounter;
import service.CarService;
import sorting.BubbleSort;
import sorting.CarComparators;
import sorting.InsertionSort;
import sorting.SelectionSort;
import sorting.SortingStrategy;
import util.ConsoleUtils;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Application {

    private final Menu menu;
    private final CarService carService;
    private final CarOccurrenceCounter occurrenceCounter;

    public Application() {
        this.menu = new Menu();
        this.carService = new CarService();
        this.occurrenceCounter = new CarOccurrenceCounter();
    }

    public void start() {
        menu.printMessage(
                "Добро пожаловать в программу сортировки автомобилей!"
        );

        boolean running = true;

        while (running) {
            menu.showMainMenu();

            int choice = menu.getChoice("Ваш выбор: ", 0, 1);

            if (choice == 1) {
                startSorting();
            } else {
                running = false;
                menu.printMessage("Программа завершена.");
            }
        }
    }

    private void startSorting() {
        InputManager.InputType inputType = menu.selectInputType();
        int count = menu.selectCollectionSize();

        List<Car> cars = carService.getCars(inputType, count);

        if (cars == null || cars.isEmpty()) {
            menu.printMessage("Список автомобилей пуст.");
            return;
        }

        menu.printMessage("\nИсходный список автомобилей:");
        printCars(cars);

        SortingStrategy strategy = selectSortingStrategy();
        carService.setSortingStrategy(strategy);

        menu.showSortTypeMenu();

        int sortType = menu.getChoice(
                "Выберите тип сортировки: ", 1, 2
        );

        List<Car> sortedCars;

        if (sortType == 1) {
            Comparator<Car> comparator = selectComparator();
            sortedCars = carService.sortCars(cars, comparator);
        } else {
            sortedCars = carService.sortEvenCars(cars, Car::getYear);
        }

        menu.printMessage("\nОтсортированный список автомобилей:");
        printCars(sortedCars);

        offerOccurrenceCount(sortedCars);

        if (selectFileWriting()) {
            carService.writeInFile(sortedCars, "result.txt");
        }
    }

    private SortingStrategy selectSortingStrategy() {
        menu.showSortingMenu();

        int choice = menu.getChoice(
                "Выберите алгоритм: ", 1, 3
        );

        Map<Integer, SortingStrategy> strategies = Map.of(
                1, new BubbleSort(),
                2, new SelectionSort(),
                3, new InsertionSort()
        );

        return strategies.get(choice);
    }

    private Comparator<Car> selectComparator() {
        menu.showComparatorMenu();

        int choice = menu.getChoice(
                "Выберите критерий: ", 1, 4
        );

        Map<Integer, Comparator<Car>> comparators = Map.of(
                1, CarComparators.byPower(),
                2, CarComparators.byModel(),
                3, CarComparators.byYear(),
                4, CarComparators.byAllFields()
        );

        return comparators.get(choice);
    }

    private void offerOccurrenceCount(List<Car> cars) {
        int choice = menu.getChoice(
                "\nПодсчитать вхождения автомобиля? (1 — да, 0 — нет): ",
                0,
                1
        );

        if (choice == 0) {
            return;
        }

        Car target = new Car.Builder(ConsoleUtils.readCarModel())
                .withPower(ConsoleUtils.readCarPower())
                .withYear(ConsoleUtils.readCarYear())
                .build();

        try {
            int count = occurrenceCounter.count(cars, target);
            menu.printMessage("Количество вхождений: " + count);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            menu.printMessage("Подсчёт вхождений прерван.");
        }
    }

    private boolean selectFileWriting() {
        menu.showFileWritingMenu();

        int choice = menu.getChoice(
                "Записать результат в файл?: ", 0, 1
        );

        return choice == 1;
    }

    private void printCars(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}