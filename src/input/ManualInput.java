package input;

import model.Car;
import util.ConsoleUtils;
import util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class ManualInput {

    public List<Car> fill(int length) {
        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        List<Car> cars = new ArrayList<>(length);

        for (int i = 0; i < length; i++) {
            ConsoleUtils.printMessage("Автомобиль #" + (i + 1));

            float power = readValidPower();
            String model = readValidModel();
            int year = readValidYear();

            cars.add(
                    new Car.Builder(model)
                            .withPower(power)
                            .withYear(year)
                            .build()
            );
        }

        return cars;
    }

    private float readValidPower() {
        while (true) {
            float power = ConsoleUtils.readFloat(
                    "Введите мощность ("
                            + InputValidator.MIN_POWER
                            + ".."
                            + InputValidator.MAX_POWER
                            + "): "
            );

            if (InputValidator.isValidPower(power)) {
                return power;
            }

            ConsoleUtils.printMessage(
                    "Некорректная мощность. Повторите ввод."
            );
        }
    }

    private String readValidModel() {
        while (true) {
            String model = ConsoleUtils.readString(
                    "Введите модель: "
            );

            if (InputValidator.isValidModel(model)) {
                return model;
            }

            ConsoleUtils.printMessage(
                    "Модель не может быть пустой. Повторите ввод."
            );
        }
    }

    private int readValidYear() {
        while (true) {
            int year = ConsoleUtils.readInt(
                    "Введите год выпуска ("
                            + InputValidator.MIN_YEAR
                            + ".."
                            + InputValidator.MAX_YEAR
                            + "): "
            );

            if (InputValidator.isValidYear(year)) {
                return year;
            }

            ConsoleUtils.printMessage(
                    "Некорректный год. Повторите ввод."
            );
        }
    }
}