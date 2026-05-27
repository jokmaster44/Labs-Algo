package org.example.Labs;

public class Laborotorna5 {

    public static void main(String[] args) {
        double[][] a = {
                {1.84, 2.25, 2.58},
                {2.32, 2.00, 2.82},
                {1.83, 2.06, 2.24}
        };

        double[] b = {-6.09, -6.96, -5.52};

        System.out.println("Лабораторна робота №5. Варіант 8");
        System.out.println("Метод: метод Гауса з одиничними коефіцієнтами");

        System.out.println("\nПочаткова система:");
        printSystem(a, b);

        double[] result = gaussWithUnitCoefficients(a, b);

        System.out.println("\nРозв'язок системи:");
        for (int i = 0; i < result.length; i++) {
            System.out.printf("x%d = %.6f%n", i + 1, result[i]);
        }

        System.out.println("\nПеревірка розв'язку:");
        checkResult(result);
    }

    // Метод Гауса з одиничними коефіцієнтами
    public static double[] gaussWithUnitCoefficients(double[][] a, double[] b) {
        int n = b.length;

        // Прямий хід
        for (int k = 0; k < n - 1; k++) {

            // Нормування k-го рядка:
            // ділимо весь рядок на діагональний елемент,
            // щоб отримати 1 на головній діагоналі.
            double pivot = a[k][k];

            for (int j = k; j < n; j++) {
                a[k][j] = a[k][j] / pivot;
            }
            b[k] = b[k] / pivot;

            // Занулення елементів під головною діагоналлю
            for (int i = k + 1; i < n; i++) {
                double factor = a[i][k];

                for (int j = k; j < n; j++) {
                    a[i][j] = a[i][j] - factor * a[k][j];
                }
                b[i] = b[i] - factor * b[k];
            }

            System.out.println("\nМатриця після кроку k = " + (k + 1) + ":");
            printSystem(a, b);
        }

        // Нормування останнього рядка
        double lastPivot = a[n - 1][n - 1];
        a[n - 1][n - 1] = a[n - 1][n - 1] / lastPivot;
        b[n - 1] = b[n - 1] / lastPivot;

        // Зворотний хід
        double[] x = new double[n];

        for (int i = n - 1; i >= 0; i--) {
            x[i] = b[i];

            for (int j = i + 1; j < n; j++) {
                x[i] = x[i] - a[i][j] * x[j];
            }
        }

        return x;
    }

    // Виведення системи у вигляді розширеної матриці
    public static void printSystem(double[][] a, double[] b) {
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b.length; j++) {
                System.out.printf("%10.4f ", a[i][j]);
            }
            System.out.printf("| %10.4f%n", b[i]);
        }
    }

    // Перевірка розв'язку підстановкою у початкову систему
    public static void checkResult(double[] x) {
        double[][] originalA = {
                {1.84, 2.25, 2.58},
                {2.32, 2.00, 2.82},
                {1.83, 2.06, 2.24}
        };

        double[] originalB = {-6.09, -6.96, -5.52};

        for (int i = 0; i < originalB.length; i++) {
            double sum = 0;

            for (int j = 0; j < x.length; j++) {
                sum += originalA[i][j] * x[j];
            }

            System.out.printf("Рівняння %d: %.6f ≈ %.6f%n", i + 1, sum, originalB[i]);
        }
    }
}