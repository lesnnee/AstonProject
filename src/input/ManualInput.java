package SandBox.Project.AstonProject.src.input;

import model.Car;
import util.ConsoleUtils;
import util.InputValidator;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ManualInput {

    public List<Car> fill(int length) {
        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        return IntStream.range(0, length)
                .mapToObj(i -> {
                    ConsoleUtils.printMessage("Автомобиль #" + (i + 1));
                    float power = readValidPower();
                    String model = readValidModel();
                    int year = readValidYear();
                    return new Car.Builder(model)
                            .withPower(power)
                            .withYear(year)
                            .build();
                })
                .collect(Collectors.toCollection(CustomList::new));
    }

    private float readValidPower() {
        while (true) {
            float power = ConsoleUtils.readCarPower();
            if (InputValidator.isValidPower(power)) {
                return power;
            }
            ConsoleUtils.printMessage("Некорректная мощность. Повторите ввод.");
        }
    }

    private String readValidModel() {
        while (true) {
            String model = ConsoleUtils.readCarModel();
            if (InputValidator.isValidModel(model)) {
                return model;
            }
            ConsoleUtils.printMessage("Модель не может быть пустой. Повторите ввод.");
        }
    }

    private int readValidYear() {
        while (true) {
            int year = ConsoleUtils.readCarYear();
            if (InputValidator.isValidYear(year)) {
                return year;
            }
            ConsoleUtils.printMessage("Некорректный год. Повторите ввод.");
        }
    }
}