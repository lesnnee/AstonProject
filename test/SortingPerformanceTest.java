import input.RandomInput;
import model.Car;
import sorting.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SortingPerformanceTest {

    private static final int COLLECTION_SIZE = 100;
    private static final Duration MAX_EXECUTION_TIME =
            Duration.ofSeconds(1);

    private static List<Car> randomCars;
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

        randomCars = List.copyOf(
                randomInput.fill(COLLECTION_SIZE)
        );

        comparator = CarComparators.byAllFields();
    }

    @ParameterizedTest(name = "{0} — сортировка {1} случайных элементов")
    @MethodSource("sortingStrategies")
    @DisplayName("Обычная сортировка выполняется в пределах установленного времени")
    void shouldSortRandomCarsWithinTimeout(SortingStrategy strategy) {

        List<Car> actual = assertTimeoutPreemptively(
                MAX_EXECUTION_TIME,
                () -> strategy.sort(randomCars, comparator),
                () -> strategy.getClass().getSimpleName()
                        + " превысил лимит времени"
        );

        assertEquals(randomCars.size(), actual.size());

        for (int i = 0; i < actual.size() - 1; i++) {
            assertTrue(
                    comparator.compare(actual.get(i), actual.get(i + 1)) <= 0,
                    "Коллекция должна быть отсортирована"
            );
        }
    }

    @ParameterizedTest(name = "{0} — sortEven на случайных элементах")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка чётных элементов выполняется в пределах установленного времени")
    void shouldSortEvenRandomCarsWithinTimeout(SortingStrategy strategy) {

        List<Car> actual = assertTimeoutPreemptively(
                MAX_EXECUTION_TIME,
                () -> strategy.sortEven(randomCars, Car::getYear),
                () -> strategy.getClass().getSimpleName()
                        + " (sortEven) превысил лимит времени"
        );

        assertEquals(randomCars.size(), actual.size());

        int previousEvenYear = Integer.MIN_VALUE;

        for (int i = 0; i < randomCars.size(); i++) {

            Car originalCar = randomCars.get(i);
            Car actualCar = actual.get(i);

            if (originalCar.getYear() % 2 != 0) {

                assertSame(
                        originalCar,
                        actualCar,
                        "Автомобили с нечётным годом должны оставаться на исходных позициях"
                );

            } else {

                assertEquals(
                        0,
                        actualCar.getYear() % 2,
                        "На позиции чётного элемента должен находиться автомобиль с чётным годом"
                );

                assertTrue(
                        actualCar.getYear() >= previousEvenYear,
                        "Автомобили с чётными годами должны быть отсортированы по возрастанию"
                );

                previousEvenYear = actualCar.getYear();
            }
        }
    }
}