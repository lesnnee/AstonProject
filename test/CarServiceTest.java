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
        bmw = new Car.Builder("BMW M3").withYear(2022).withPower(510.0f).build();
        audi = new Car.Builder("Audi A4").withYear(2019).withPower(190.0f).build();
        lada = new Car.Builder("Lada Vesta").withYear(2018).withPower(106.0f).build();

        unsortedCars = new ArrayList<>(List.of(bmw, audi, lada));
    }

    @Test
    @DisplayName("sortCars корректно сортирует список с помощью переданной стратегии и компаратора")
    void shouldSortCarsUsingGivenStrategyAndComparator() {
        SortingStrategy strategy = new InsertionSort();
        Comparator<Car> comparator = CarComparators.byYear();

        List<Car> result = carService.sortCars(unsortedCars, strategy, comparator);

        assertEquals(List.of(lada, audi, bmw), result);
    }

    @Test
    @DisplayName("sortCars передаёт в стратегию защитную копию списка, не мутируя исходный")
    void shouldPassDefensiveCopyToStrategyAndNotMutateOriginalList() {
        List<Car> originalBefore = new ArrayList<>(unsortedCars);

        SortingStrategy mutatingStrategy = (list, comparator) -> {
            list.clear();
            return List.of(lada);
        };

        List<Car> result = carService.sortCars(unsortedCars, mutatingStrategy, CarComparators.byModel());

        assertEquals(originalBefore, unsortedCars,
                "CarService должен защищать исходную коллекцию от изменений внутри SortingStrategy");
        assertEquals(List.of(lada), result);
    }

    @Test
    @DisplayName("sortCars выбрасывает IllegalArgumentException, если любой из аргументов null")
    void shouldThrowExceptionWhenSortArgumentsAreNull() {
        SortingStrategy strategy = new InsertionSort();
        Comparator<Car> comparator = CarComparators.byModel();

        assertThrows(IllegalArgumentException.class,
                () -> carService.sortCars(null, strategy, comparator),
                "Должно быть исключение при cars == null");

        assertThrows(IllegalArgumentException.class,
                () -> carService.sortCars(unsortedCars, null, comparator),
                "Должно быть исключение при sortingStrategy == null");

        assertThrows(IllegalArgumentException.class,
                () -> carService.sortCars(unsortedCars, strategy, null),
                "Должно быть исключение при comparator == null");
    }

    @Test
    @DisplayName("getCars выбрасывает IllegalArgumentException при некорректном размере коллекции")
    void shouldThrowExceptionWhenCountIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> carService.getCars(0),
                "Размер 0 должен отклоняться до запроса типа ввода");

        assertThrows(IllegalArgumentException.class,
                () -> carService.getCars(-5),
                "Отрицательный размер должен отклоняться до запроса типа ввода");
    }
}
