package input;

import model.Car;
import util.ConsoleUtils;
import util.InputValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileInput {

    private static final String DEFAULT_FILE = "resources/cars.txt";
    private static final String DELIMITER = ";";

    private final Path filePath;

    public FileInput() {
        this(Path.of(DEFAULT_FILE));
    }

    public FileInput(Path filePath) {
        this.filePath = filePath;
    }

    public List<Car> fill(int length) {
        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        List<Car> cars = new ArrayList<>();
        List<String> lines;

        try {
            lines = Files.readAllLines(filePath);
        } catch (IOException e) {
            ConsoleUtils.printMessage(
                    "Не удалось прочитать файл: " + filePath
                            + " (" + e.getMessage() + ")"
            );
            return cars;
        }

        int lineNumber = 0;

        for (String line : lines) {
            lineNumber++;

            if (cars.size() >= length) {
                break;
            }

            if (line == null || line.trim().isEmpty()) {
                continue;
            }

            Car car = parseLine(line, lineNumber);

            if (car != null) {
                cars.add(car);
            }
        }

        if (cars.size() < length) {
            ConsoleUtils.printMessage(
                    "В файле найдено " + cars.size()
                            + " корректных записей (запрошено "
                            + length + ")."
            );
        }

        return cars;
    }

    private Car parseLine(String line, int lineNumber) {
        String[] parts = line.split(DELIMITER, -1);

        if (parts.length != 3) {
            ConsoleUtils.printMessage(
                    "Строка " + lineNumber
                            + " пропущена: неверное количество полей."
            );
            return null;
        }

        String powerValue = parts[0].trim();
        String model = parts[1].trim();
        String yearValue = parts[2].trim();

        if (!InputValidator.isFloat(powerValue)
                || !InputValidator.isInteger(yearValue)) {
            ConsoleUtils.printMessage(
                    "Строка " + lineNumber
                            + " пропущена: мощность или год не число."
            );
            return null;
        }

        float power = Float.parseFloat(powerValue.replace(',', '.'));
        int year = Integer.parseInt(yearValue);

        if (!InputValidator.isValidPower(power)
                || !InputValidator.isValidModel(model)
                || !InputValidator.isValidYear(year)) {
            ConsoleUtils.printMessage(
                    "Строка " + lineNumber
                            + " пропущена: данные не прошли валидацию."
            );
            return null;
        }

        return new Car.Builder(model)
                .withPower(power)
                .withYear(year)
                .build();
    }
}