import model.Car;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("Создание автомобиля со всеми заполненными полями через Builder")
    void shouldCreateCarWithAllFields() {
        String expectedModel = "Toyota Camry";
        float expectedPower = 249.0f;
        int expectedYear = 2022;

        Car car = new Car.Builder(expectedModel)
                .withPower(expectedPower)
                .withYear(expectedYear)
                .build();

        assertNotNull(car, "Объект Car не должен быть null");
        assertEquals(expectedModel, car.getModel(), "Модель должна совпадать с переданной в Builder");
        assertEquals(expectedPower, car.getPower(), 0.001f, "Мощность должна совпадать с переданной в Builder");
        assertEquals(expectedYear, car.getYear(), "Год выпуска должен совпадать с переданным в Builder");
    }

    @Test
    @DisplayName("Создание автомобиля только с обязательным полем model использует стабильные дефолтные значения")
    void shouldUseDefaultValuesWhenOptionalFieldsOmitted() {
        Car firstDefaultCar = new Car.Builder("Lada Vesta").build();
        Car secondDefaultCar = new Car.Builder("Kia Rio").build();

        assertEquals("Lada Vesta", firstDefaultCar.getModel());
        assertEquals(firstDefaultCar.getPower(), secondDefaultCar.getPower(), 0.001f,
                "Мощность по умолчанию должна быть одинаковой");
        assertEquals(firstDefaultCar.getYear(), secondDefaultCar.getYear(),
                "Год по умолчанию должен быть одинаковым");
    }

    @Test
    @DisplayName("Создание автомобиля с одним необязательным полем не меняет дефолтные значения других")
    void shouldKeepOtherDefaultValuesWhenOnlyOneOptionalFieldSet() {
        Car defaultCar = new Car.Builder("Base Model").build();
        float customPower = defaultCar.getPower() + 100.0f;
        int customYear = defaultCar.getYear() - 5;

        Car carWithPowerOnly = new Car.Builder("BMW M3")
                .withPower(customPower)
                .build();

        assertEquals("BMW M3", carWithPowerOnly.getModel());
        assertEquals(customPower, carWithPowerOnly.getPower(), 0.001f);
        assertEquals(defaultCar.getYear(), carWithPowerOnly.getYear(),
                "Установка power не должна менять год по умолчанию");

        Car carWithYearOnly = new Car.Builder("Audi A4")
                .withYear(customYear)
                .build();

        assertEquals("Audi A4", carWithYearOnly.getModel());
        assertEquals(customYear, carWithYearOnly.getYear());
        assertEquals(defaultCar.getPower(), carWithYearOnly.getPower(), 0.001f,
                "Установка year не должна менять мощность по умолчанию");
    }

    @Test
    @DisplayName("Повторный вызов build() создает независимые экземпляры Car")
    void shouldCreateDistinctInstancesFromSameBuilder() {
        Car.Builder builder = new Car.Builder("Ford Focus")
                .withPower(125.0f)
                .withYear(2018);

        Car firstCar = builder.build();
        Car secondCar = builder.withYear(2019).build();

        assertNotSame(firstCar, secondCar, "Каждый вызов build() должен возвращать новый объект");
        assertEquals(2018, firstCar.getYear(), "Изменение Builder не должно влиять на уже созданный объект");
        assertEquals(2019, secondCar.getYear());
    }
}
