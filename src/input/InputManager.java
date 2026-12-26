package input;

import model.Car;
import util.InputValidator;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class InputManager {

    public enum InputType {
        MANUAL,
        RANDOM,
        FILE
    }

    private final Map<InputType, Function<Integer, List<Car>>> inputStrategies;

    public InputManager() {
        this(new ManualInput(), new RandomInput(), new FileInput());
    }

    public InputManager(
            ManualInput manualInput,
            RandomInput randomInput,
            FileInput fileInput) {

        if (manualInput == null || randomInput == null || fileInput == null) {
            throw new IllegalArgumentException("Способы заполнения не могут быть null.");
        }

        inputStrategies = new EnumMap<>(InputType.class);
        inputStrategies.put(InputType.MANUAL, manualInput::fill);
        inputStrategies.put(InputType.RANDOM, randomInput::fill);
        inputStrategies.put(InputType.FILE, fileInput::fill);
    }

    public List<Car> fill(InputType type, int length) {
        if (type == null) {
            throw new IllegalArgumentException("Способ заполнения не может быть null.");
        }

        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException("Некорректная длина коллекции: " + length);
        }

        Function<Integer, List<Car>> strategy = inputStrategies.get(type);

        if (strategy == null) {
            throw new IllegalArgumentException("Неизвестный способ заполнения: " + type);
        }

        return strategy.apply(length);
    }
}