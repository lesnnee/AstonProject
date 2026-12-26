import input.RandomInput;
import model.Car;
import sorting.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class SortingPerformanceTest {

    private static final int COLLECTION_SIZE = 100;
    private static final Duration MAX_EXECUTION_TIME = Duration.ofMillis(200);

    private static List<Car> randomCars;
    private static List<Car> expectedSortedByAllFields;
    private static List<Car> expectedSortedEven;
    private static Comparator<Car> comparator;

    static Stream<SortingStrategy> sortingStrategies() {
        return Stream.of(
                new BubbleSort(),
                new SelectionSort(),
                new InsertionSort()
        );
    }

    @BeforeAll
    static void setUpOnce() {
        RandomInput randomInput = new RandomInput();
        randomCars = List.copyOf(randomInput.fill(COLLECTION_SIZE));

        comparator = CarComparators.byAllFields();
        List<Car> copy = new ArrayList<>(randomCars);
        copy.sort(comparator);
        expectedSortedByAllFields = List.copyOf(copy);

        SortingStrategy referenceStrategy = (source, comp) -> {
            List<Car> list = new ArrayList<>(source);
            list.sort(comp);
            return list;
        };
        expectedSortedEven = List.copyOf(referenceStrategy.sortEven(randomCars, Car::getYear));
    }

    @ParameterizedTest(name = "{0} — сортировка " + COLLECTION_SIZE + " случайных элементов")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка " + COLLECTION_SIZE + " элементов укладывается в лимит времени и совпадает с эталоном")
    void shouldSortRandomCarsWithinTimeout(SortingStrategy strategy) {
        List<Car> actual = assertTimeoutPreemptively(
                MAX_EXECUTION_TIME,
                () -> strategy.sort(randomCars, comparator),
                () -> strategy.getClass().getSimpleName() + " превысил лимит времени (" + MAX_EXECUTION_TIME.toMillis() + " мс)"
        );

        assertEquals(expectedSortedByAllFields, actual,
                "Результат сортировки случайных данных не совпадает с эталонным");
    }

    @ParameterizedTest(name = "{0} — sortEven на " + COLLECTION_SIZE + " случайных элементах")
    @MethodSource("sortingStrategies")
    @DisplayName("sortEven на " + COLLECTION_SIZE + " элементах укладывается в лимит времени и совпадает с эталоном")
    void shouldSortEvenRandomCarsWithinTimeout(SortingStrategy strategy) {
        List<Car> actual = assertTimeoutPreemptively(
                MAX_EXECUTION_TIME,
                () -> strategy.sortEven(randomCars, Car::getYear),
                () -> strategy.getClass().getSimpleName() + " (sortEven) превысил лимит времени"
        );

        assertEquals(expectedSortedEven, actual,
                "Результат sortEven на случайных данных не совпадает с эталонным");
    }
}
