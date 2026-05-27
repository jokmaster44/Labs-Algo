package org.example;

import java.util.Scanner;

public class AplStarter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("1 - Лінійний алгоритм");
            System.out.println("2 - Розгалужений алгоритм");
            System.out.println("3 - Циклічний алгоритм");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    runLinearAlgorithm(scanner);
                    break;
                case 2:
                    runBranchingAlgorithm(scanner);
                    break;
                case 3:
                    runCyclicAlgorithm(scanner);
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

    private static void runLinearAlgorithm(Scanner scanner) {
        System.out.println("\nЛінійний алгоритм");

        System.out.print("Введіть b: ");
        double b = scanner.nextDouble();

        System.out.print("Введіть c: ");
        double c = scanner.nextDouble();

        double result = linearAlg(b, c);

        if (!Double.isNaN(result)) {
            System.out.println("Результат = " + result);
        }
    }

    private static void runBranchingAlgorithm(Scanner scanner) {
        System.out.println("\nРозгалужений алгоритм");

        System.out.print("Введіть a: ");
        double a = scanner.nextDouble();

        System.out.print("Введіть b: ");
        double b = scanner.nextDouble();

        System.out.print("Введіть x: ");
        double x = scanner.nextDouble();

        double result = branchingAlg(a, b, x);

        System.out.println("Результат y = " + result);
    }

    private static void runCyclicAlgorithm(Scanner scanner) {
        System.out.println("\nЦиклічний алгоритм");

        System.out.print("Введіть n: ");
        int n = scanner.nextInt();

        if (n < 1) {
            System.out.println("Помилка: n має бути більше або дорівнювати 1.");
            return;
        }

        long result = cyclicAlg(n);

        System.out.println("Результат f = " + result);
    }

    public static double linearAlg(double b, double c) {
        if (b < 0 || c < 0) {
            System.out.println("Помилка: b та c не можуть бути від'ємними.");
            return Double.NaN;
        }

        return (b * Math.sqrt(c) / Math.pow(2, b))
                - (c * Math.sqrt(b) / Math.pow(2, c));
    }

    public static double branchingAlg(double a, double b, double x) {
        if (x > 0) {
            return a * Math.pow(x, 3) - b * Math.pow(x, 2);
        } else {
            return b * Math.pow(x, 3) + a * Math.pow(x, 2);
        }
    }

    public static long cyclicAlg(int n) {
        long product = 1;
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            long factorial = factorial(i);

            product *= factorial;
            sum += factorial;
        }

        return product - sum;
    }

    public static long factorial(int number) {
        long result = 1;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }
}