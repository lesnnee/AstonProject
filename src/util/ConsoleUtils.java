package util;

import model.Car;
import java.util.List;
import java.util.Scanner;

public final class ConsoleUtils {

    public static final String MSG_SEPARATOR = "--------------------------------------------------";
    public static final String MSG_EMPTY_LIST = "Список автомобилей пуст.";

    public static final String PROMPT_COLLECTION_SIZE = "Введите количество автомобилей (от 1 до 10000): ";
    public static final String PROMPT_CAR_MODEL = "Введите модель автомобиля: ";
    public static final String PROMPT_CAR_YEAR = "Введите год выпуска (" + InputValidator.MIN_YEAR + "–" + InputValidator.MAX_YEAR + "): ";
    public static final String PROMPT_CAR_POWER = "Введите мощность двигателя в л.с. (" + InputValidator.MIN_POWER + "–" + InputValidator.MAX_POWER + "): ";

    public static final String ERR_INVALID_INT = "Ошибка: введите корректное целое число.";
    public static final String ERR_INVALID_FLOAT = "Ошибка: введите корректное число (например, 150.5).";
    public static final String ERR_OUT_OF_RANGE = "Ошибка: число должно быть в диапазоне от %d до %d.%n";
    public static final String ERR_INVALID_MODEL = "Ошибка: название модели не может быть пустым.";
    public static final String ERR_INVALID_YEAR = "Ошибка: год должен быть в диапазоне от " + InputValidator.MIN_YEAR + " до " + InputValidator.MAX_YEAR + ".";
    public static final String ERR_INVALID_POWER = "Ошибка: мощность должна быть от " + InputValidator.MIN_POWER + " до " + InputValidator.MAX_POWER + ".";
    public static final String ERR_INVALID_SIZE = "Ошибка: размер коллекции должен быть от " + InputValidator.MIN_COLLECTION_SIZE + " до " + InputValidator.MAX_COLLECTION_SIZE + ".";

    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleUtils() {
    }

    public static int readMenuChoice(String menuPrompt, int min, int max) {
        while (true) {
            int value = readInt(menuPrompt);
            if (InputValidator.isValidMenuChoice(value, min, max)) {
                return value;
            }
            System.out.printf(ERR_OUT_OF_RANGE, min, max);
        }
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    public static String readNonEmptyString(String prompt, String errorMessage) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isValidModel(input)) {
                return input;
            }
            System.out.println(errorMessage);
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isInteger(input)) {
                return Integer.parseInt(input);
            }
            System.out.println(ERR_INVALID_INT);
        }
    }

    public static float readFloat(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (InputValidator.isFloat(input)) {
                return Float.parseFloat(input.replace(',', '.'));
            }
            System.out.println(ERR_INVALID_FLOAT);
        }
    }

    public static int readCollectionSize() {
        while (true) {
            int size = readInt(PROMPT_COLLECTION_SIZE);
            if (InputValidator.isValidCollectionSize(size)) {
                return size;
            }
            System.out.println(ERR_INVALID_SIZE);
        }
    }

    public static String readCarModel() {
        return readNonEmptyString(PROMPT_CAR_MODEL, ERR_INVALID_MODEL);
    }

    public static int readCarYear() {
        while (true) {
            int year = readInt(PROMPT_CAR_YEAR);
            if (InputValidator.isValidYear(year)) {
                return year;
            }
            System.out.println(ERR_INVALID_YEAR);
        }
    }

    public static float readCarPower() {
        while (true) {
            float power = readFloat(PROMPT_CAR_POWER);
            if (InputValidator.isValidPower(power)) {
                return power;
            }
            System.out.println(ERR_INVALID_POWER);
        }
    }

    public static void printMessage(String message) {
        System.out.println(message);
    }

    public static void printCars(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            System.out.println(MSG_EMPTY_LIST);
            return;
        }

        System.out.println(MSG_SEPARATOR);
        System.out.printf("%-4s | %-20s | %-6s | %-10s%n", "№", "Модель", "Год", "Мощность");
        System.out.println(MSG_SEPARATOR);

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            System.out.printf("%-4d | %-20s | %-6d | %-8.1f л.с.%n",
                    i + 1,
                    car.getModel(),
                    car.getYear(),
                    car.getPower()
            );
        }
        System.out.println(MSG_SEPARATOR);
    }
}
