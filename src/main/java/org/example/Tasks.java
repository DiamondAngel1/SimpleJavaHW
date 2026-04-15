package org.example;

import java.util.*;

public class Tasks {
    // Завдання 1 — Вивід тексту
    static void task1() {
        System.out.println("“Your time is limited,");
        System.out.println("so don’t waste it");
        System.out.println("living someone else’s life”");
        System.out.println("Steve Jobs");
    }

    // Завдання 2 — Відсоток від числа
    static void task2() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть число:");
        double value = scanner.nextDouble();
        System.out.println("Введіть відсоток:");
        double percent = scanner.nextDouble();

        double result = value * percent / 100;
        System.out.printf("%.0f%% від %.0f = %.2f\n", percent, value, result);
    }

    // Завдання 3 — створення числа яке містить 3 інших числа
    static void task3() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть три цифри:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int number = a * 100 + b * 10 + c;
        System.out.println("Сформоване число: " + number);
    }

    // Завдання 4 — Перестановка в 6-ти значному числі
    // 1-го і 6-го елемента та 2-го і 5-го
    static void task4() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть шестизначне число:");
        int num = scanner.nextInt();

        if (num >= 100000 && num <= 999999) {
            String str = String.valueOf(num);
            char[] digits = str.toCharArray();

            char temp = digits[0];
            digits[0] = digits[5];
            digits[5] = temp;

            temp = digits[1];
            digits[1] = digits[4];
            digits[4] = temp;

            String result = new String(digits);
            System.out.println("Результат: " + result);
        } else {
            System.out.println("Помилка! Це не шестизначне число.");
        }
    }

    // Завдання 5 — Вивід пори року
    static void task5() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть номер місяця (1-12):");
        int month = scanner.nextInt();

        if (month == 12 || month == 1 || month == 2) {
            System.out.println("Winter");
        } else if (month >= 3 && month <= 5) {
            System.out.println("Spring");
        } else if (month >= 6 && month <= 8) {
            System.out.println("Summer");
        } else if (month >= 9 && month <= 11) {
            System.out.println("Autumn");
        } else {
            System.out.println("Помилка! Місяць має бути від 1 до 12.");
        }
    }

    // Завдання 6 — Конвертація метрів
    static void task6() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть кількість метрів:");
        double meters = scanner.nextDouble();

        System.out.println("Оберіть одиницю для конвертації (1 - милі, 2 - дюйми, 3 - ярди):");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.printf("%.2f метрів = %.4f миль\n", meters, meters / 1609.34);
                break;
            case 2:
                System.out.printf("%.2f метрів = %.2f дюймів\n", meters, meters * 39.37);
                break;
            case 3:
                System.out.printf("%.2f метрів = %.2f ярдів\n", meters, meters * 1.094);
                break;
            default:
                System.out.println("Помилка! Невірний вибір.");
        }
    }

    // Завдання 7 — Непарні числа у діапазоні
    static void task7() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть перше число:");
        int a = scanner.nextInt();
        System.out.println("Введіть друге число:");
        int b = scanner.nextInt();

        int start = Math.min(a, b);
        int end = Math.max(a, b);

        System.out.println("Непарні числа у діапазоні:");
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Завдання 8 — Таблиці множення в діапазоні
    static void task8() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть початок діапазону:");
        int start = scanner.nextInt();
        System.out.println("Введіть кінець діапазону:");
        int end = scanner.nextInt();

        for (int i = start; i <= end; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%d * %d = %d\t", i, j, i * j);
            }
            System.out.println();
        }
    }

    // Завдання 9 — Робота з одновимірним масивом
    static void task9() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть розмір масиву:");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        Random rand = new Random();

        System.out.println("Масив:");
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(21) - 10; // випадкові числа від -10 до 10
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int min = arr[0], max = arr[0];
        int negatives = 0, positives = 0, zeros = 0;

        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
            if (num < 0) negatives++;
            else if (num > 0) positives++;
            else zeros++;
        }

        System.out.println("Мінімальне значення: " + min);
        System.out.println("Максимальне значення: " + max);
        System.out.println("Кількість від’ємних: " + negatives);
        System.out.println("Кількість додатних: " + positives);
        System.out.println("Кількість нулів: " + zeros);
    }
    // Завдання 10 — Створення масивів на основі умов
    static void task10() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть розмір масиву:");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        Random rand = new Random();

        System.out.println("Початковий масив:");
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(21) - 10; // від -10 до 10
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        List<Integer> positives = new ArrayList<>();

        for (int num : arr) {
            if (num % 2 == 0) evens.add(num);
            else odds.add(num);

            if (num < 0) negatives.add(num);
            else if (num > 0) positives.add(num);
        }

        System.out.println("Парні числа: " + evens);
        System.out.println("Непарні числа: " + odds);
        System.out.println("Від’ємні числа: " + negatives);
        System.out.println("Додатні числа: " + positives);
    }

    // Завдання 11 — лінія символів
    static void task11(int length, String direction, char symbol) {
        if (direction.equalsIgnoreCase("horizontal")) {
            for (int i = 0; i < length; i++) {
                System.out.print(symbol);
            }
            System.out.println();
        } else if (direction.equalsIgnoreCase("vertical")) {
            for (int i = 0; i < length; i++) {
                System.out.println(symbol);
            }
        } else {
            System.out.println("Помилка! Напрям має бути 'horizontal' або 'vertical'.");
        }
    }

    // Завдання 12 — сортування масиву
    static void task12() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть розмір масиву:");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        Random rand = new Random();

        System.out.println("Початковий масив:");
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100); // числа від 0 до 99
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Оберіть порядок сортування (1 - зростання, 2 - спадання):");
        int choice = scanner.nextInt();

        if (choice == 1) {
            Arrays.sort(arr);
            System.out.println("Масив після сортування за зростанням:");
        } else if (choice == 2) {
            Arrays.sort(arr);
            // розвертаємо масив
            for (int i = 0; i < size / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[size - 1 - i];
                arr[size - 1 - i] = temp;
            }
            System.out.println("Масив після сортування за спаданням:");
        } else {
            System.out.println("Помилка! Невірний вибір.");
            return;
        }

        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }
}
