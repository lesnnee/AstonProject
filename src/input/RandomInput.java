package AstonProject.src.input;

import AstonProject.src.util.InputValidator;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomInput {

    private static final String[] MODELS = {
            "Lada", "BMW", "Audi", "Toyota", "Kia", "Ford", "Volvo", "Tesla"
    };

    private final Random random;

    public RandomInput() {
        this(new Random());
    }

    public RandomInput(Random random) {
        this.random = random;
    }

    public List<Car> fill(int length) {
        if (!InputValidator.validateLength(length)) {
            throw new IllegalArgumentException("Некорректная длина коллекции: " + length);
        }

        int minYear = InputValidator.MIN_YEAR;
        int maxYear = Year.now().getValue();

        List<Car> cars = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            int power = InputValidator.MIN_POWER
                    + random.nextInt(InputValidator.MAX_POWER - InputValidator.MIN_POWER + 1);
            String model = MODELS[random.nextInt(MODELS.length)];
            int year = minYear + random.nextInt(maxYear - minYear + 1);

            if (!InputValidator.validateCar(power, model, year)) {
                throw new IllegalStateException("Сгенерированы некорректные данные");
            }
            cars.add(new Car.Builder().power(power).model(model).year(year).build());
        }
        return cars;
    }
}