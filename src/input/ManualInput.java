package AstonProject.src.input;

import AstonProject.src.util.ConsoleUtils;
import AstonProject.src.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class ManualInput {

    public List<Car> fill(int length) {
        if (!InputValidator.validateLength(length)) {
            throw new IllegalArgumentException("Некорректная длина коллекции: " + length);
        }

        List<Car> cars = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            ConsoleUtils.printMessage("Автомобиль #" + (i + 1));
            int power = readValidPower();
            String model = readValidModel();
            int year = readValidYear();
            cars.add(new Car.Builder().power(power).model(model).year(year).build());
        }
        return cars;
    }

    private int readValidPower() {
        while (true) {
            Integer power = ConsoleUtils.readInt("Введите мощность (4..4600): ");
            if (power != null && InputValidator.validatePower(power)) {
                return power;
            }
            ConsoleUtils.printMessage("Некорректная мощность. Повторите ввод.");
        }
    }

    private String readValidModel() {
        while (true) {
            String model = ConsoleUtils.readString("Введите модель: ");
            if (InputValidator.validateModel(model)) {
                return model.trim();
            }
            ConsoleUtils.printMessage("Модель не может быть пустой. Повторите ввод.");
        }
    }

    private int readValidYear() {
        while (true) {
            Integer year = ConsoleUtils.readInt("Введите год выпуска (1886..текущий): ");
            if (year != null && InputValidator.validateYear(year)) {
                return year;
            }
            ConsoleUtils.printMessage("Некорректный год. Повторите ввод.");
        }
    }
}
