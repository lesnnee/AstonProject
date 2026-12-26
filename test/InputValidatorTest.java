import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import util.InputValidator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InputValidatorTest {

    // --- Тесты isValidModel ---

    @ParameterizedTest(name = "Валидная модель: \"{0}\"")
    @ValueSource(strings = {"Toyota Camry", "BMW M3", "A", "  Lada Vesta  ", "ВАЗ-2107"})
    @DisplayName("isValidModel возвращает true для непустых строк")
    void shouldAcceptValidModels(String model) {
        assertTrue(InputValidator.isValidModel(model));
    }

    @ParameterizedTest(name = "Невалидная модель: \"{0}\"")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    @DisplayName("isValidModel возвращает false для null, пустых строк и строк из пробелов")
    void shouldRejectInvalidModels(String model) {
        assertFalse(InputValidator.isValidModel(model));
    }

    // --- Тесты isValidYear ---

    @Test
    @DisplayName("isValidYear принимает граничные и внутренние значения диапазона")
    void shouldAcceptValidYears() {
        assertTrue(InputValidator.isValidYear(InputValidator.MIN_YEAR));
        assertTrue(InputValidator.isValidYear(InputValidator.MAX_YEAR));
        assertTrue(InputValidator.isValidYear(2020));
    }

    @Test
    @DisplayName("isValidYear отклоняет годы за пределами допустимого диапазона и отрицательные числа")
    void shouldRejectInvalidYears() {
        assertFalse(InputValidator.isValidYear(InputValidator.MIN_YEAR - 1));
        assertFalse(InputValidator.isValidYear(InputValidator.MAX_YEAR + 1));
        assertFalse(InputValidator.isValidYear(0));
        assertFalse(InputValidator.isValidYear(-1995));
    }

    // --- Тесты isValidPower ---

    @Test
    @DisplayName("isValidPower принимает граничные и нормальные значения мощности")
    void shouldAcceptValidPower() {
        assertTrue(InputValidator.isValidPower(InputValidator.MIN_POWER));
        assertTrue(InputValidator.isValidPower(InputValidator.MAX_POWER));
        assertTrue(InputValidator.isValidPower(150.5f));
    }

    @ParameterizedTest(name = "Невалидная мощность: {0}")
    @ValueSource(floats = {
            0.0f,
            -10.0f,
            InputValidator.MIN_POWER - 0.1f,
            InputValidator.MAX_POWER + 0.1f,
            Float.NaN,
            Float.POSITIVE_INFINITY,
            Float.NEGATIVE_INFINITY
    })
    @DisplayName("isValidPower отклоняет ноль, отрицательные значения, выход за границы и NaN/Infinity")
    void shouldRejectInvalidPower(float power) {
        assertFalse(InputValidator.isValidPower(power));
    }

    // --- Тесты isValidCollectionSize ---

    @Test
    @DisplayName("isValidCollectionSize принимает граничные и внутренние значения размера")
    void shouldAcceptValidCollectionSizes() {
        assertTrue(InputValidator.isValidCollectionSize(InputValidator.MIN_COLLECTION_SIZE));
        assertTrue(InputValidator.isValidCollectionSize(InputValidator.MAX_COLLECTION_SIZE));
        assertTrue(InputValidator.isValidCollectionSize(100));
    }

    @Test
    @DisplayName("isValidCollectionSize отклоняет значения за пределами [MIN_COLLECTION_SIZE, MAX_COLLECTION_SIZE]")
    void shouldRejectInvalidCollectionSizes() {
        assertFalse(InputValidator.isValidCollectionSize(InputValidator.MIN_COLLECTION_SIZE - 1));
        assertFalse(InputValidator.isValidCollectionSize(InputValidator.MAX_COLLECTION_SIZE + 1));
        assertFalse(InputValidator.isValidCollectionSize(0));
        assertFalse(InputValidator.isValidCollectionSize(-50));
    }

    // --- Тесты isValidMenuChoice ---

    @ParameterizedTest(name = "choice={0}, min={1}, max={2}")
    @CsvSource({
            "0, 0, 3",
            "2, 0, 3",
            "3, 0, 3"
    })
    @DisplayName("isValidMenuChoice принимает значения внутри и на границах [min, max]")
    void shouldAcceptValidMenuChoices(int choice, int min, int max) {
        assertTrue(InputValidator.isValidMenuChoice(choice, min, max));
    }

    @ParameterizedTest(name = "choice={0}, min={1}, max={2}")
    @CsvSource({
            "-1, 0, 3",
            "4, 0, 3",
            "10, 1, 5"
    })
    @DisplayName("isValidMenuChoice отклоняет значения за пределами [min, max]")
    void shouldRejectInvalidMenuChoices(int choice, int min, int max) {
        assertFalse(InputValidator.isValidMenuChoice(choice, min, max));
    }

    // --- Тесты парсинга строк: isInteger и isFloat ---

    @ParameterizedTest(name = "Валидное целое: \"{0}\"")
    @ValueSource(strings = {"0", "42", "-15", "  100  ", "2147483647"})
    @DisplayName("isInteger возвращает true для корректных целых чисел")
    void shouldIdentifyValidIntegers(String input) {
        assertTrue(InputValidator.isInteger(input));
    }

    @ParameterizedTest(name = "Невалидное целое: \"{0}\"")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "abc", "12.5", "12,5", "99999999999999999999"})
    @DisplayName("isInteger возвращает false для текста, дробных чисел, пустых строк и переполнения int")
    void shouldRejectInvalidIntegers(String input) {
        assertFalse(InputValidator.isInteger(input));
    }

    @ParameterizedTest(name = "Валидный float: \"{0}\"")
    @ValueSource(strings = {"100", "150.5", "150,5", "-12.34", "  0.5  "})
    @DisplayName("isFloat возвращает true для чисел с точкой, запятой и целых чисел")
    void shouldIdentifyValidFloats(String input) {
        assertTrue(InputValidator.isFloat(input));
    }

    @ParameterizedTest(name = "Невалидный float: \"{0}\"")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "not_a_number", "12.3.4", "150 л.с."})
    @DisplayName("isFloat возвращает false для некорректных строк и пустого ввода")
    void shouldRejectInvalidFloats(String input) {
        assertFalse(InputValidator.isFloat(input));
    }
}
