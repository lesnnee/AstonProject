package input;

import model.Car;
import util.ConsoleUtils;
import util.InputValidator;

import java.util.List;

public class InputManager {

    public enum InputType {
        MANUAL,
        RANDOM,
        FILE
    }

    private final ManualInput manualInput;
    private final RandomInput randomInput;
    private final FileInput fileInput;

    public InputManager() {
        this.manualInput = new ManualInput();
        this.randomInput = new RandomInput();
        this.fileInput = new FileInput();
    }

    public InputManager(
            ManualInput manualInput,
            RandomInput randomInput,
            FileInput fileInput) {

        this.manualInput = manualInput;
        this.randomInput = randomInput;
        this.fileInput = fileInput;
    }

    public List<Car> fill() {
        InputType type = readInputType();
        int length = readLength();

        return fill(type, length);
    }

    public List<Car> fill(InputType type, int length) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Способ заполнения не может быть null."
            );
        }

        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        switch (type) {
            case MANUAL:
                return manualInput.fill(length);

            case RANDOM:
                return randomInput.fill(length);

            case FILE:
                return fileInput.fill(length);

            default:
                throw new IllegalStateException(
                        "Неизвестный способ заполнения: " + type
                );
        }
    }

    private InputType readInputType() {
        while (true) {
            ConsoleUtils.printMessage("Выберите способ заполнения:");
            ConsoleUtils.printMessage("1 - Вручную");
            ConsoleUtils.printMessage("2 - Случайно");
            ConsoleUtils.printMessage("3 - Из файла");

            String choice = ConsoleUtils.readString("Ваш выбор: ");

            switch (choice) {
                case "1":
                    return InputType.MANUAL;

                case "2":
                    return InputType.RANDOM;

                case "3":
                    return InputType.FILE;

                default:
                    ConsoleUtils.printMessage(
                            "Некорректный выбор. Повторите ввод."
                    );
            }
        }
    }

    private int readLength() {
        while (true) {
            String raw = ConsoleUtils.readString(
                    "Введите длину коллекции: "
            );

            if (InputValidator.isInteger(raw)) {
                int length = Integer.parseInt(raw);

                if (InputValidator.isValidCollectionSize(length)) {
                    return length;
                }
            }

            ConsoleUtils.printMessage(
                    "Некорректная длина. Введите число от "
                            + InputValidator.MIN_COLLECTION_SIZE
                            + " до "
                            + InputValidator.MAX_COLLECTION_SIZE
                            + "."
            );
        }
    }

    public List<Car> fill(int length) {
        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        InputType type = readInputType();

        return fill(type, length);
    }
}