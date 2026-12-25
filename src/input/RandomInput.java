package SandBox.Project.AstonProject.src.input;

import model.Car;
import util.InputValidator;

import java.time.Year;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RandomInput {

    private static final String[] MODELS = {
            "Lada", "BMW", "Audi", "Toyota",
            "Kia", "Ford", "Volvo", "Tesla"
    };

    private final Random random;

    public RandomInput() {
        this(new Random());
    }

    public RandomInput(Random random) {
        if (random == null) {
            throw new IllegalArgumentException(
                    "Генератор случайных чисел не может быть null."
            );
        }
        this.random = random;
    }

    public List<Car> fill(int length) {
        if (!InputValidator.isValidCollectionSize(length)) {
            throw new IllegalArgumentException(
                    "Некорректная длина коллекции: " + length
            );
        }

        int minYear = InputValidator.MIN_YEAR;
        int maxYear = Math.min(Year.now().getValue(), InputValidator.MAX_YEAR);

        return IntStream.range(0, length)
                .mapToObj(i -> {
                    float power = InputValidator.MIN_POWER
                            + random.nextFloat()
                            * (InputValidator.MAX_POWER - InputValidator.MIN_POWER);
                    String model = MODELS[random.nextInt(MODELS.length)];
                    int year = minYear + random.nextInt(maxYear - minYear + 1);

                    if (!InputValidator.isValidPower(power)
                            || !InputValidator.isValidModel(model)
                            || !InputValidator.isValidYear(year)) {
                        throw new IllegalStateException("Сгенерированы некорректные данные.");
                    }

                    return new Car.Builder(model)
                            .withPower(power)
                            .withYear(year)
                            .build();
                })
                .collect(Collectors.toCollection(CustomList::new));
    }
}