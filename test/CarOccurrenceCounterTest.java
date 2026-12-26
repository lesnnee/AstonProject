import model.Car;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import service.CarOccurrenceCounter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarOccurrenceCounterTest {

    private CarOccurrenceCounter counter;
    private Car bmw;
    private Car audi;

    @BeforeEach
    void setUp() {
        counter = new CarOccurrenceCounter();

        bmw = new Car.Builder("BMW")
                .withPower(200.0f)
                .withYear(2020)
                .build();

        audi = new Car.Builder("Audi")
                .withPower(150.0f)
                .withYear(2019)
                .build();
    }

    @Test
    @DisplayName("Подсчёт нескольких одинаковых автомобилей")
    void shouldCountMultipleOccurrences() throws InterruptedException {
        List<Car> cars = List.of(bmw, audi, bmw, bmw, audi);

        int result = counter.count(cars, bmw);

        assertEquals(3, result);
    }

    @Test
    @DisplayName("Возвращает ноль, если совпадений нет")
    void shouldReturnZeroWhenNoOccurrences() throws InterruptedException {
        List<Car> cars = List.of(audi, audi);

        assertEquals(0, counter.count(cars, bmw));
    }

    @Test
    @DisplayName("Возвращает ноль для пустой коллекции")
    void shouldReturnZeroForEmptyCollection() throws InterruptedException {
        assertEquals(0, counter.count(List.of(), bmw));
    }

    @Test
    @DisplayName("Находит единственное совпадение")
    void shouldCountSingleOccurrence() throws InterruptedException {
        List<Car> cars = List.of(audi, bmw, audi);

        assertEquals(1, counter.count(cars, bmw));
    }

    @Test
    @DisplayName("Учитывает регистр названия модели")
    void shouldCompareModelCaseSensitively() throws InterruptedException {
        Car lowercaseBmw = new Car.Builder("bmw")
                .withPower(200.0f)
                .withYear(2020)
                .build();

        List<Car> cars = List.of(bmw, lowercaseBmw);

        assertEquals(1, counter.count(cars, bmw));
    }

    @Test
    @DisplayName("Учитывает мощность при сравнении автомобилей")
    void shouldComparePower() throws InterruptedException {
        Car anotherBmw = new Car.Builder("BMW")
                .withPower(250.0f)
                .withYear(2020)
                .build();

        assertEquals(1, counter.count(List.of(bmw, anotherBmw), bmw));
    }

    @Test
    @DisplayName("Учитывает год выпуска при сравнении автомобилей")
    void shouldCompareYear() throws InterruptedException {
        Car anotherBmw = new Car.Builder("BMW")
                .withPower(200.0f)
                .withYear(2021)
                .build();

        assertEquals(1, counter.count(List.of(bmw, anotherBmw), bmw));
    }

    @Test
    @DisplayName("Выбрасывает исключение при null вместо коллекции")
    void shouldThrowExceptionWhenCarsAreNull() {
        assertThrows(
                NullPointerException.class,
                () -> counter.count(null, bmw)
        );
    }

    @Test
    @DisplayName("Выбрасывает исключение при null вместо целевого автомобиля")
    void shouldThrowExceptionWhenTargetIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> counter.count(List.of(bmw), null)
        );
    }
}