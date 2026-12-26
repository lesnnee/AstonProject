package app;

import model.Car;
import service.CarService;
import sorting.SortingStrategy;
import sorting.BubbleSort;
import sorting.SelectionSort;
import sorting.InsertionSort;
import sorting.CarComparators;
import util.InputValidator;

import java.util.Comparator;
import java.util.List;

public class Application {

    private final Menu menu;
    private final CarService carService;

    public Application() {
        this.menu = new Menu();
        this.carService = new CarService();
    }

    public void start() {
        menu.printMessage(
                "Добро пожаловать в программу сортировки автомобилей!"
        );

        boolean running = true;

        while (running) {
            menu.showMainMenu();

            int choice = menu.getChoice("Ваш выбор: ", 0, 1);

            switch (choice) {
                case 1:
                    startSorting();
                    break;

                case 0:
                    running = false;
                    menu.printMessage("Программа завершена.");
                    break;

                default:
                    throw new IllegalStateException(
                            "Неизвестный пункт меню."
                    );
            }
        }
    }

    private void startSorting() {
        int count = menu.getChoice(
                "Введите количество автомобилей: ",
                InputValidator.MIN_COLLECTION_SIZE,
                InputValidator.MAX_COLLECTION_SIZE
        );

        List<Car> cars = carService.getCars(count);

        if (cars == null || cars.isEmpty()) {
            menu.printMessage("Список автомобилей пуст.");
            return;
        }

        menu.printMessage("\nИсходный список автомобилей:");
        printCars(cars);

        SortingStrategy strategy = selectSortingStrategy();

        menu.showSortTypeMenu();

        int sortType = menu.getChoice(
                "Выберите тип сортировки: ", 1, 2
        );

        List<Car> sortedCars;

        if (sortType == 1) {
            Comparator<Car> comparator = selectComparator();

            sortedCars = carService.sortCars(
                    cars,
                    strategy,
                    comparator
            );

        } else {
            sortedCars = carService.sortEvenCars(
                    cars,
                    strategy,
                    Car::getYear
            );
        }

        menu.printMessage("\nОтсортированный список автомобилей:");
        printCars(sortedCars);

        if (selectFileWriting()) {
            carService.writeInFile(sortedCars, "result.txt");
        }
    }

    private SortingStrategy selectSortingStrategy() {
        menu.showSortingMenu();

        int choice = menu.getChoice(
                "Выберите алгоритм: ", 1, 3
        );

        switch (choice) {
            case 1:
                return new BubbleSort();

            case 2:
                return new SelectionSort();

            case 3:
                return new InsertionSort();

            default:
                throw new IllegalStateException(
                        "Неизвестный алгоритм сортировки."
                );
        }
    }

    private Comparator<Car> selectComparator() {
        menu.showComparatorMenu();

        int choice = menu.getChoice(
                "Выберите критерий: ", 1, 4
        );

        switch (choice) {
            case 1:
                return CarComparators.byPower();

            case 2:
                return CarComparators.byModel();

            case 3:
                return CarComparators.byYear();

            case 4:
                return CarComparators.byAllFields();

            default:
                throw new IllegalStateException(
                        "Неизвестный критерий сортировки."
                );
        }
    }

    private boolean selectFileWriting() {
        menu.showFileWritingMenu();

        int choice = menu.getChoice(
                "Записать в файл?: ", 0, 1
        );

        return choice > 0;
    }

    private void printCars(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}