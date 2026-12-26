package app;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);

    public void showMainMenu() {
        System.out.println("\n===== МЕНЮ =====");
        System.out.println("1. Начать сортировку");
        System.out.println("0. Выход");
    }

    public void showSortingMenu() {
        System.out.println("\n===== ВЫБОР АЛГОРИТМА =====");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
    }

    public void showSortTypeMenu() {
        System.out.println("\n===== ТИП СОРТИРОВКИ =====");
        System.out.println("1. Обычная сортировка");
        System.out.println("2. Сортировка только элементов с чётным годом выпуска");
    }

    public void showComparatorMenu() {
        System.out.println("\n===== КРИТЕРИЙ СОРТИРОВКИ =====");
        System.out.println("1. По мощности");
        System.out.println("2. По модели");
        System.out.println("3. По году выпуска");
        System.out.println("4. По всем трём полям");
    }

    public void showFileWritingMenu() {
        System.out.println("\n===== ЗАПИСЬ В ФАЙЛ =====");
        System.out.println("1. Да");
        System.out.println("0. Нет");
    }

    public int getChoice(String message, int min, int max) {
        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    return choice;
                }

                System.out.println(
                        "Выберите значение от " + min + " до " + max + "."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Ошибка! Необходимо ввести целое число."
                );
            }
        }
    }

    public boolean askToContinue() {
        System.out.println("\nПродолжить работу?");
        System.out.println("1. Да");
        System.out.println("0. Нет");

        return getChoice("Ваш выбор: ", 0, 1) == 1;
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}