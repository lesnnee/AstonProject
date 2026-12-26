import input.InputManager;
import model.Car;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import service.CarService;
import sorting.CarComparators;
import sorting.InsertionSort;
import sorting.SortingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarServiceTest {

    private CarService carService;
    private Car bmw;
    private Car audi;
    private Car lada;
    private List<Car> unsortedCars;

    @BeforeEach
    void setUp() {
        carService = new CarService();

        bmw = new Car.Builder("BMW M3")
                .withYear(2022)
                .withPower(510.0f)
                .build();

        audi = new Car.Builder("Audi A4")
                .withYear(2019)
                .withPower(190.0f)
                .build();

        lada = new Car.Builder("Lada Vesta")
                .withYear(2018)
                .withPower(106.0f)
                .build();

        unsortedCars = new ArrayList<>(List.of(bmw, audi, lada));
    }

    @Test
    @DisplayName("Сервис сортирует автомобили выбранной стратегией и компаратором")
    void shouldSortCarsUsingSelectedStrategyAndComparator() {
        carService.setSortingStrategy(new InsertionSort());

        Comparator<Car> comparator = CarComparators.byYear();

        List<Car> result = carService.sortCars(unsortedCars, comparator);

        assertEquals(List.of(lada, audi, bmw), result);
    }

    @Test
    @DisplayName("Сервис не изменяет исходную коллекцию при сортировке")
    void shouldNotMutateOriginalList() {
        carService.setSortingStrategy(new InsertionSort());

        List<Car> originalBefore = new ArrayList<>(unsortedCars);

        carService.sortCars(unsortedCars, CarComparators.byYear());

        assertEquals(originalBefore, unsortedCars);
    }

    @Test
    @DisplayName("Сервис передаёт стратегии защитную копию коллекции")
    void shouldPassDefensiveCopyToStrategy() {
        List<Car> originalBefore = new ArrayList<>(unsortedCars);

        SortingStrategy mutatingStrategy = (list, comparator) -> {
            list.clear();
            return List.of(lada);
        };

        carService.setSortingStrategy(mutatingStrategy);

        List<Car> result = carService.sortCars(
                unsortedCars,
                CarComparators.byModel()
        );

        assertEquals(originalBefore, unsortedCars);
        assertEquals(List.of(lada), result);
    }

    @Test
    @DisplayName("Сервис отклоняет null вместо стратегии")
    void shouldThrowExceptionWhenStrategyIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> carService.setSortingStrategy(null)
        );
    }

    @Test
    @DisplayName("Сервис отклоняет сортировку без установленной стратегии")
    void shouldThrowExceptionWhenStrategyIsNotSet() {
        assertThrows(
                IllegalArgumentException.class,
                () -> carService.sortCars(
                        unsortedCars,
                        CarComparators.byYear()
                )
        );
    }

    @Test
    @DisplayName("Сервис отклоняет null вместо коллекции или компаратора")
    void shouldThrowExceptionWhenSortArgumentsAreNull() {
        carService.setSortingStrategy(new InsertionSort());

        assertThrows(
                IllegalArgumentException.class,
                () -> carService.sortCars(
                        null,
                        CarComparators.byYear()
                )
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> carService.sortCars(
                        unsortedCars,
                        null
                )
        );
    }

    @Test
    @DisplayName("getCars отклоняет некорректный размер коллекции")
    void shouldThrowExceptionWhenCountIsInvalid() {
        assertThrows(
                IllegalArgumentException.class,
                () -> carService.getCars(InputManager.InputType.RANDOM, 0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> carService.getCars(InputManager.InputType.RANDOM, -5)
        );
    }
}