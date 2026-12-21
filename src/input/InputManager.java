package AstonProject.src.input;


import AstonProject.src.util.ConsoleUtils;
import AstonProject.src.util.InputValidator;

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
    public InputManager(ManualInput manualInput,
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
            throw new IllegalArgumentException("Способ заполнения не может быть null");
        }
        if (!InputValidator.validateLength(length)) {
            throw new IllegalArgumentException("Некорректная длина коллекции: " + length);
        }

        switch (type) {
            case MANUAL:
                return manualInput.fill(length);
            case RANDOM:
                return randomInput.fill(length);
            case FILE:
                return fileInput.fill(length);
            default:
                throw new IllegalStateException("Неизвестный способ заполнения: " + type);
        }
    }
    private InputType readInputType() {
        while (true) {
            ConsoleUtils.printMessage("Выберите способ заполнения:");
            ConsoleUtils.printMessage("1 - Вручную");
            ConsoleUtils.printMessage("2 - Случайно");
            ConsoleUtils.printMessage("3 - Из файла");

            String choice = ConsoleUtils.readString("Ваш выбор: ").trim();
            switch (choice) {
                case "1":
                    return InputType.MANUAL;
                case "2":
                    return InputType.RANDOM;
                case "3":
                    return InputType.FILE;
                default:
                    ConsoleUtils.printMessage("Некорректный выбор. Повторите ввод.");
            }
        }
    }
    private int readLength() {
        while (true) {
            String raw = ConsoleUtils.readString("Введите длину коллекции: ").trim();
            Integer parsed = InputValidator.parseLength(raw);
            if (parsed != null && InputValidator.validateLength(parsed)) {
                return parsed;
            }
            ConsoleUtils.printMessage("Некорректная длина. Введите положительное целое число.");
        }
    }
}