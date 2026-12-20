package util;

import java.time.Year;

public final class InputValidator {

    public static final int MIN_YEAR = 1886;
    public static final int MAX_YEAR = Year.now().getValue() + 1;
    public static final float MIN_POWER = 1.0f;
    public static final float MAX_POWER = 5000.0f;
    public static final int MIN_COLLECTION_SIZE = 1;
    public static final int MAX_COLLECTION_SIZE = 10_000;

    private InputValidator() {
    }

    public static boolean isValidModel(String model) {
        return model != null && !model.trim().isEmpty();
    }

    public static boolean isValidYear(int year) {
        return year >= MIN_YEAR && year <= MAX_YEAR;
    }

    public static boolean isValidPower(float power) {
        return !Float.isNaN(power)
                && !Float.isInfinite(power)
                && power >= MIN_POWER
                && power <= MAX_POWER;
    }

    public static boolean isValidCollectionSize(int size) {
        return size >= MIN_COLLECTION_SIZE && size <= MAX_COLLECTION_SIZE;
    }

    public static boolean isValidMenuChoice(int choice, int min, int max) {
        return choice >= min && choice <= max;
    }

    public static boolean isInteger(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(input.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isFloat(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        try {
            Float.parseFloat(input.trim().replace(',', '.'));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
