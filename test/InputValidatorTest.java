package AstonProject.test;


import AstonProject.util.InputValidator;

import java.time.Year;

/**
 * Ручные тесты InputValidator (без JUnit).
 * Запуск: java test.InputValidatorTest
 */
public class InputValidatorTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testValidatePower();
        testValidateModel();
        testValidateYear();
        testValidateLength();
        testParseInt();
        testParseLength();
        testValidateCar();

        System.out.println("Пройдено: " + passed + ", провалено: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testValidatePower() {
        check("power 3 -> false", !InputValidator.validatePower(3));
        check("power 4 -> true", InputValidator.validatePower(4));
        check("power 4600 -> true", InputValidator.validatePower(4600));
        check("power 4601 -> false", !InputValidator.validatePower(4601));
        check("power 0 -> false", !InputValidator.validatePower(0));
        check("power -5 -> false", !InputValidator.validatePower(-5));
    }

    private static void testValidateModel() {
        check("model null -> false", !InputValidator.validateModel(null));
        check("model empty -> false", !InputValidator.validateModel(""));
        check("model spaces -> false", !InputValidator.validateModel("   "));
        check("model Ok -> true", InputValidator.validateModel("Ok"));
        check("model trimmed -> true", InputValidator.validateModel("  Toyota  "));
    }

    private static void testValidateYear() {
        int current = Year.now().getValue();
        check("year 1885 -> false", !InputValidator.validateYear(1885));
        check("year 1886 -> true", InputValidator.validateYear(1886));
        check("year current -> true", InputValidator.validateYear(current));
        check("year current+1 -> false", !InputValidator.validateYear(current + 1));
    }

    private static void testValidateLength() {
        check("length 0 -> false", !InputValidator.validateLength(0));
        check("length 1 -> true", InputValidator.validateLength(1));
        check("length MAX_VALUE -> false", !InputValidator.validateLength(Integer.MAX_VALUE));
        check("length -1 -> false", !InputValidator.validateLength(-1));
    }

    private static void testParseInt() {
        check("parse null -> null", InputValidator.parseInt(null) == null);
        check("parse empty -> null", InputValidator.parseInt("") == null);
        check("parse spaces -> null", InputValidator.parseInt("   ") == null);
        check("parse abc -> null", InputValidator.parseInt("abc") == null);
        check("parse 42 -> 42", Integer.valueOf(42).equals(InputValidator.parseInt("42")));
        check("parse ' 42 ' -> 42", Integer.valueOf(42).equals(InputValidator.parseInt(" 42 ")));
        check("parse 4.2 -> null", InputValidator.parseInt("4.2") == null);
    }

    private static void testParseLength() {
        check("parseLength 10 -> 10", Integer.valueOf(10).equals(InputValidator.parseLength("10")));
        check("parseLength xyz -> null", InputValidator.parseLength("xyz") == null);
    }

    private static void testValidateCar() {
        check("car ok", InputValidator.validateCar(150, "Toyota", 2020));
        check("car bad power", !InputValidator.validateCar(3, "Toyota", 2020));
        check("car empty model", !InputValidator.validateCar(150, "  ", 2020));
        check("car bad year", !InputValidator.validateCar(150, "Toyota", 1885));
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("ПРОВАЛ: " + name);
        }
    }
}