package org.example.Labs;

public class Laborotorna4 {

    public static void main(String[] args) {
        double a = 1.0;
        double b = 2.0;
        double epsilon = 0.000001;

        System.out.println("Лабораторна робота №4. Варіант 8");
        System.out.println("Метод: метод дотичних (метод Ньютона)");
        System.out.println("Рівняння: sin^2(x + pi/2) - x^2 / 4 = 0");
        System.out.println("Проміжок: [" + a + "; " + b + "]");
        System.out.println("Точність epsilon = " + epsilon);

        if (function(a) * function(b) > 0) {
            System.out.println("На заданому проміжку корінь не відокремлено.");
            return;
        }

        double startX = chooseStartPoint(a, b);

        NewtonResult result = newtonMethod(startX, epsilon);

        System.out.println("\nПочаткове наближення x0 = " + startX);
        System.out.println("Знайдений корінь x = " + result.root);
        System.out.println("Кількість ітерацій k = " + result.iterations);
        System.out.println("Значення f(x) = " + function(result.root));
    }

    // Задана функція:
    // f(x) = sin^2(x + pi/2) - x^2 / 4.
    // Оскільки sin(x + pi/2) = cos(x), використовуємо f(x) = cos^2(x) - x^2 / 4.
    public static double function(double x) {
        return Math.pow(Math.cos(x), 2) - Math.pow(x, 2) / 4.0;
    }

    // Перша похідна функції:
    // f'(x) = -sin(2x) - x / 2.
    public static double derivative(double x) {
        return -Math.sin(2 * x) - x / 2.0;
    }

    // Друга похідна функції:
    // f''(x) = -2cos(2x) - 1/2.
    // Вона потрібна для вибору початкового наближення.
    public static double secondDerivative(double x) {
        return -2 * Math.cos(2 * x) - 0.5;
    }

    // Для методу Ньютона початкову точку вибирають так,
    // щоб f(x0) * f''(x0) > 0.
    public static double chooseStartPoint(double a, double b) {
        if (function(a) * secondDerivative(a) > 0) {
            return a;
        }

        return b;
    }

    public static NewtonResult newtonMethod(double x0, double epsilon) {
        int iterations = 0;
        double xPrevious;
        double xCurrent = x0;

        do {
            xPrevious = xCurrent;
            xCurrent = xPrevious - function(xPrevious) / derivative(xPrevious);
            iterations++;

            System.out.printf(
                    "Ітерація %d: x = %.10f, f(x) = %.10f%n",
                    iterations,
                    xCurrent,
                    function(xCurrent)
            );

        } while (Math.abs(xCurrent - xPrevious) > epsilon);

        return new NewtonResult(xCurrent, iterations);
    }

    static class NewtonResult {
        double root;
        int iterations;

        NewtonResult(double root, int iterations) {
            this.root = root;
            this.iterations = iterations;
        }
    }
}