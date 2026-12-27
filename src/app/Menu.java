package app;

import input.InputManager;
import util.ConsoleUtils;
import util.InputValidator;

import java.util.Map;

public class Menu {

    public void showMainMenu() {
        System.out.println("\n===== ГЛАВНОЕ МЕНЮ =====");
        System.out.println("1. Загрузить коллекцию автомобилей");
        System.out.println("2. Настроить сортировку");
        System.out.println("3. Выполнить сортировку");
        System.out.println("0. Выход");
    }

    public InputManager.InputType selectInputType() {
        System.out.println("\n===== СПОСОБ ЗАПОЛНЕНИЯ =====");
        System.out.println("1. Вручную");
        System.out.println("2. Случайно");
        System.out.println("3. Из файла");

        int choice = getChoice("Ваш выбор: ", 1, 3);

        Map<Integer, InputManager.InputType> types = Map.of(
                1, InputManager.InputType.MANUAL,
                2, InputManager.InputType.RANDOM,
                3, InputManager.InputType.FILE
        );

        return types.get(choice);
    }

    public int selectCollectionSize() {
        return getChoice(
                "Введите количество автомобилей: ",
                InputValidator.MIN_COLLECTION_SIZE,
                InputValidator.MAX_COLLECTION_SIZE
        );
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
            String input = ConsoleUtils.readString(message);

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

    public void printMessage(String message) {
        System.out.println(message);
    }
}