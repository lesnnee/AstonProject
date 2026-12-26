import model.Car;
import sorting.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SortingTest {

    private Car bmw;
    private Car audi;
    private Car toyota;
    private Car lada;
    private List<Car> unsortedCars;

    static Stream<SortingStrategy> sortingStrategies() {
        return Stream.of(
                new BubbleSort(),
                new SelectionSort(),
                new InsertionSort()
        );
    }

    @BeforeEach
    void setUp() {
        bmw = new Car.Builder("BMW M3").withYear(2022).withPower(510.0f).build();
        audi = new Car.Builder("Audi A4").withYear(2019).withPower(190.0f).build();
        toyota = new Car.Builder("Toyota Camry").withYear(2020).withPower(249.0f).build();
        lada = new Car.Builder("Lada Vesta").withYear(2018).withPower(106.0f).build();

        unsortedCars = List.of(bmw, audi, toyota, lada);
    }

    @ParameterizedTest(name = "{0} — сортировка по модели")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка по модели в алфавитном порядке")
    void shouldSortByModel(SortingStrategy strategy) {
        List<Car> sorted = strategy.sort(unsortedCars, CarComparators.byModel());

        assertEquals(List.of(audi, bmw, lada, toyota), sorted);
    }

    @ParameterizedTest(name = "{0} — сортировка по году выпуска")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка по году выпуска по возрастанию")
    void shouldSortByYear(SortingStrategy strategy) {
        List<Car> sorted = strategy.sort(unsortedCars, CarComparators.byYear());

        assertEquals(List.of(lada, audi, toyota, bmw), sorted);
    }

    @ParameterizedTest(name = "{0} — сортировка по мощности")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка по мощности по возрастанию")
    void shouldSortByPower(SortingStrategy strategy) {
        List<Car> sorted = strategy.sort(unsortedCars, CarComparators.byPower());

        assertEquals(List.of(lada, audi, toyota, bmw), sorted);
    }

    @ParameterizedTest(name = "{0} — каскадная сортировка по всем полям")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка по всем полям (Модель -> Год -> Мощность)")
    void shouldSortByAllFields(SortingStrategy strategy) {
        Car audiOld = new Car.Builder("Audi A4").withYear(2015).withPower(220.0f).build();
        Car audiNewWeak = new Car.Builder("Audi A4").withYear(2019).withPower(150.0f).build();
        Car audiNewStrong = new Car.Builder("Audi A4").withYear(2019).withPower(190.0f).build();

        List<Car> input = List.of(audiNewStrong, audiOld, audiNewWeak);
        List<Car> sorted = strategy.sort(input, CarComparators.byAllFields());

        assertEquals(List.of(audiOld, audiNewWeak, audiNewStrong), sorted);
    }

    @ParameterizedTest(name = "{0} — граничные случаи (пустой список и 1 элемент)")
    @MethodSource("sortingStrategies")
    @DisplayName("Корректная работа с пустым списком и списком из одного элемента")
    void shouldHandleEmptyAndSingleElementLists(SortingStrategy strategy) {
        List<Car> emptyResult = strategy.sort(Collections.emptyList(), CarComparators.byYear());
        assertTrue(emptyResult.isEmpty());

        List<Car> singleList = List.of(bmw);
        List<Car> singleResult = strategy.sort(singleList, CarComparators.byYear());
        assertEquals(List.of(bmw), singleResult);
    }

    @ParameterizedTest(name = "{0} — исходный список не мутирует")
    @MethodSource("sortingStrategies")
    @DisplayName("Сортировка не изменяет порядок элементов в исходном списке")
    void shouldNotMutateSourceList(SortingStrategy strategy) {
        List<Car> original = new ArrayList<>(unsortedCars);
        List<Car> copyBeforeSort = new ArrayList<>(original);

        strategy.sort(original, CarComparators.byYear());

        assertEquals(copyBeforeSort, original, "Исходный список не должен изменяться после сортировки");
    }

    @ParameterizedTest(name = "{0} — проверка sortEven через эталонную сортировку")
    @MethodSource("sortingStrategies")
    @DisplayName("sortEven возвращает тот же результат, что и эталонная реализация на базе стандартной сортировки Java")
    void shouldMatchReferenceSortEvenImplementation(SortingStrategy strategy) {
        SortingStrategy referenceStrategy = (source, comparator) -> {
            List<Car> copy = new ArrayList<>(source);
            copy.sort(comparator);
            return copy;
        };

        List<Car> expected = referenceStrategy.sortEven(unsortedCars, Car::getYear);
        List<Car> actual = strategy.sortEven(unsortedCars, Car::getYear);

        assertEquals(expected, actual,
                "Результат sortEven для " + strategy.getClass().getSimpleName() + " должен совпадать с эталонным");
    }
}
