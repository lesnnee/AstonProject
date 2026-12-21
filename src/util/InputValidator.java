package AstonProject.src.util;

import java.time.Year;

public class InputValidator {
    public static final int MIN_POWER = 4;
    public static final int MAX_POWER = 4600;
    public static final int MIN_YEAR = 1886;

    private InputValidator(){

    }

    public static boolean validateLength(int length){
        return length > 0 && length < Integer.MAX_VALUE;
    }

    public static Integer parseLength(String raw){
        return parseInt(raw);
    }

    public static boolean validatePower(int power){
        return power >= MIN_POWER && power <= MAX_POWER;
    }

    public static boolean validateModel(String model){
        return model != null && !model.trim().isEmpty();
    }

    public static boolean validateYear(int year){
        return year >= MIN_YEAR && year <= Year.now().getValue();
    }

    public static Integer parseInt(String raw){
        if(raw == null){
            return null;
        }
        String trimmed = raw.trim();
        if(trimmed.isEmpty()){
            return null;
        }
        try{
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean validateCar(int power, String model, int year){
        return validatePower(power) && validateModel(model) && validateYear(year);
    }
}
