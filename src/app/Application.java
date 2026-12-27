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

    private List<Car> cars;
    private SortingStrategy selectedStrategy;
    private Comparator<Car> selectedComparator;
    private int selectedSortType;

    public Application() {
        this.menu = new Menu();
        this.carService = new CarService();
        this.occurrenceCounter = new CarOccurrenceCounter();

        this.cars = null;
        this.selectedStrategy = null;
        this.selectedComparator = null;
        this.selectedSortType = 0;
    }

    public void start() {
        menu.printMessage(
                "Добро пожаловать в программу сортировки автомобилей!"
        );

        boolean running = true;

        while (running) {
            menu.showMainMenu();

            int choice = menu.getChoice("Ваш выбор: ", 0, 3);

            if (choice == 1) {
                loadCars();
            } else if (choice == 2) {
                configureSorting();
            } else if (choice == 3) {
                executeSorting();
            } else {
                running = false;
                menu.printMessage("Программа завершена.");
            }
        }
    }

    /**
     * Загрузка новой коллекции автомобилей.
     */
    private void loadCars() {
        InputManager.InputType inputType = menu.selectInputType();
        int count = menu.selectCollectionSize();

        List<Car> loadedCars = carService.getCars(inputType, count);

        if (loadedCars == null || loadedCars.isEmpty()) {
            menu.printMessage("Список автомобилей пуст.");
            return;
        }

        cars = loadedCars;

        // Для новой коллекции настройки нужно выбрать заново.
        selectedStrategy = null;
        selectedComparator = null;
        selectedSortType = 0;

        menu.printMessage("\nКоллекция автомобилей загружена:");
        printCars(cars);
    }

    /**
     * Настройка алгоритма и типа сортировки.
     * Сама сортировка здесь не выполняется.
     */
    private void configureSorting() {
        if (cars == null || cars.isEmpty()) {
            menu.printMessage(
                    "Сначала необходимо загрузить коллекцию автомобилей."
            );
            return;
        }

        SortingStrategy strategy = selectSortingStrategy();

        menu.showSortTypeMenu();

        int sortType = menu.getChoice(
                "Выберите тип сортировки: ", 1, 2
        );

        Comparator<Car> comparator = null;

        if (sortType == 1) {
            comparator = selectComparator();
        }

        // Сохраняем настройки для последующего выполнения.
        selectedStrategy = strategy;
        selectedSortType = sortType;
        selectedComparator = comparator;

        carService.setSortingStrategy(selectedStrategy);

        menu.printMessage("\nНастройки сортировки сохранены.");
        menu.printMessage(
                "Выбранный алгоритм: " + selectedStrategy.getClass().getSimpleName()
        );

        if (sortType == 1) {
            menu.printMessage("Тип сортировки: обычная.");
        } else {
            menu.printMessage(
                    "Тип сортировки: только автомобили с чётным годом выпуска."
            );
        }

        menu.printMessage(
                "Для запуска сортировки выберите соответствующий пункт меню."
        );
    }

    /**
     * Непосредственное выполнение ранее настроенной сортировки.
     */
    private void executeSorting() {
        if (cars == null || cars.isEmpty()) {
            menu.printMessage(
                    "Сначала необходимо загрузить коллекцию автомобилей."
            );
            return;
        }

        if (selectedStrategy == null || selectedSortType == 0) {
            menu.printMessage(
                    "Сначала необходимо настроить сортировку."
            );
            return;
        }

        List<Car> sortedCars;

        if (selectedSortType == 1) {
            sortedCars = carService.sortCars(cars, selectedComparator);
        } else {
            sortedCars = carService.sortEvenCars(cars, Car::getYear);
        }

        menu.printMessage("\nОтсортированный список автомобилей:");
        printCars(sortedCars);

        offerOccurrenceCount(sortedCars);

        if (selectFileWriting()) {
            carService.writeInFile(sortedCars, "result.txt");
        }

        // Запрещаем повторную сортировку этой же коллекции.
        cars = null;
        selectedStrategy = null;
        selectedComparator = null;
        selectedSortType = 0;

        menu.printMessage(
                "\nСортировка завершена. Для новой сортировки загрузите коллекцию."
        );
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