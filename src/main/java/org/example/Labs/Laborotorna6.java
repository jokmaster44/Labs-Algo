package org.example.Labs;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Laborotorna6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nЛабораторна робота №6. Варіант 8");
            System.out.println("Тема: Машина Тьюринга");
            System.out.println("Завдання: Z = X + Y, де X і Y — двійкові числа");
            System.out.println("1 - Введення з клавіатури");
            System.out.println("2 - Введення з файлу");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    inputFromKeyboard(scanner);
                    break;
                case 2:
                    inputFromFile(scanner);
                    break;
                case 0:
                    System.out.println("Завершення програми.");
                    break;
                default:
                    System.out.println("Помилка: такого пункту меню немає.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void inputFromKeyboard(Scanner scanner) {
        System.out.print("Введіть перше двійкове число X: ");
        String x = scanner.nextLine();

        System.out.print("Введіть друге двійкове число Y: ");
        String y = scanner.nextLine();

        processInput(x, y);
    }

    private static void inputFromFile(Scanner scanner) {
        System.out.print("Введіть шлях до файлу: ");
        String filePath = scanner.nextLine();

        try {
            Scanner fileScanner = new Scanner(new File(filePath));

            String x = fileScanner.nextLine();
            String y = fileScanner.nextLine();

            fileScanner.close();

            processInput(x, y);

        } catch (FileNotFoundException e) {
            System.out.println("Помилка: файл не знайдено.");
        }
    }

    private static void processInput(String x, String y) {
        if (!isBinary(x) || !isBinary(y)) {
            System.out.println("Помилка: числа мають містити тільки символи 0 та 1.");
            return;
        }

        String initialTape = x + "+" + y;
        String result = turingBinaryAddition(x, y);

        System.out.println("\nПочаткова стрічка машини Тьюринга:");
        System.out.println(initialTape);

        System.out.println("\nРезультат додавання:");
        System.out.println(result);

        System.out.println("\nКінцева стрічка машини Тьюринга:");
        System.out.println(result);
    }

    private static boolean isBinary(String number) {
        if (number == null || number.isEmpty()) {
            return false;
        }

        for (int i = 0; i < number.length(); i++) {
            char symbol = number.charAt(i);

            if (symbol != '0' && symbol != '1') {
                return false;
            }
        }

        return true;
    }

    // Імітація додавання двох двійкових чисел на машині Тьюринга.
    // Додавання виконується справа наліво з урахуванням переносу.
    private static String turingBinaryAddition(String x, String y) {
        StringBuilder result = new StringBuilder();

        int i = x.length() - 1;
        int j = y.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int bitX = 0;
            int bitY = 0;

            if (i >= 0) {
                bitX = x.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                bitY = y.charAt(j) - '0';
                j--;
            }

            int sum = bitX + bitY + carry;

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }
}