

package org.example.Labs;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Laborotorna2 {

    private static final Random random = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Лабораторна робота №2. Варіант 8 =====");
            System.out.println("1 - Ввести масив з клавіатури");
            System.out.println("2 - Автоматичне дослідження часу сортування");
            System.out.println("0 - Вихід");
            System.out.print("Оберіть пункт меню: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    runManualSort(scanner);
                    break;
                case 2:
                    runTimeResearch();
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

    private static void runManualSort(Scanner scanner) {
        System.out.print("Введіть кількість елементів масиву: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Помилка: розмір масиву має бути більше 0.");
            return;
        }

        int[] array = new int[n];

        System.out.println("Введіть елементи масиву:");
        for (int i = 0; i < n; i++) {
            System.out.print("array[" + i + "] = ");
            array[i] = scanner.nextInt();
        }

        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(array));

        heapSort(array);

        System.out.println("Відсортований масив:");
        System.out.println(Arrays.toString(array));
    }

    private static void runTimeResearch() {
        int[] sizes = {1000, 2000, 3000, 4000, 5000, 7000, 10000, 15000, 20000, 30000};

        System.out.println("\nРозмір масиву | Час сортування, нс | n * log2(n)");
        System.out.println("------------------------------------------------");

        for (int size : sizes) {
            int[] array = generateRandomArray(size);

            long startTime = System.nanoTime();
            heapSort(array);
            long endTime = System.nanoTime();

            long duration = endTime - startTime;
            double theoretical = size * (Math.log(size) / Math.log(2));

            System.out.printf("%12d | %18d | %.2f%n", size, duration, theoretical);
        }
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100000);
        }

        return array;
    }

    public static void heapSort(int[] array) {
        int n = array.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            swap(array, 0, i);
            heapify(array, i, 0);
        }
    }

    private static void heapify(int[] array, int heapSize, int rootIndex) {
        int largest = rootIndex;

        int leftChild = 2 * rootIndex + 1;
        int rightChild = 2 * rootIndex + 2;

        if (leftChild < heapSize && array[leftChild] > array[largest]) {
            largest = leftChild;
        }

        if (rightChild < heapSize && array[rightChild] > array[largest]) {
            largest = rightChild;
        }

        if (largest != rootIndex) {
            swap(array, rootIndex, largest);
            heapify(array, heapSize, largest);
        }
    }

    private static void swap(int[] array, int firstIndex, int secondIndex) {
        int temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }
}
