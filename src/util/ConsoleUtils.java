package AstonProject.src.util;


import java.util.Scanner;

public final class ConsoleUtils {
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleUtils(){}

    public static void printMessage(String message){
        System.out.println(message);
    }

    public static String readString(String prompt){
        while (true){
            System.out.print(prompt);
            String value = SCANNER.nextLine();
            if(value != null && !value.trim().isEmpty()) {
                return value;
            }
            printMessage("Ввод не может быть пустым. Укажите не пустое значение.");
        }
    }


    public static Integer readInt(String prompt){
        String raw = readString(prompt);
        return InputValidator.parseInt(raw);
    }

}
