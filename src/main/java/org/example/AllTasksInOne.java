package org.example;

public class AllTasksInOne {
    public static void main(String[] args) {
        System.out.println("=== Задание 0: Арифметические операции над двумя int ===");
        task0_ArithmeticInt();

        System.out.println("\n=== Задание 1: Арифметические операции над int и double ===");
        task1_MixedArithmetic();

        System.out.println("\n=== Задание 2: Логические операции ===");
        task2_LogicalOperations();

        System.out.println("\n=== Задание 4: Переполнение при арифметических операциях ===");
        task4_OverflowExample();
    }

    // Задание 0: Арифметические операции над двумя int
    private static void task0_ArithmeticInt() {
        int a = 15;
        int b = 4;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b)); // целочисленное деление
        System.out.println("a % b = " + (a % b)); // остаток от деления
    }

    // Задание 1: Арифметические операции над int и double
    private static void task1_MixedArithmetic() {
        int x = 10;
        double y = 3.5;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("x + y = " + (x + y));
        System.out.println("x - y = " + (x - y));
        System.out.println("x * y = " + (x * y));
        System.out.println("x / y = " + (x / y));
        System.out.println("y / x = " + (y / x));
    }

    // Задание 2: Логические операции
    private static void task2_LogicalOperations() {
        int num1 = 10;
        int num2 = 20;

        System.out.println("num1 = " + num1);
        System.out.println("num2 = " + num2);
        System.out.println("num1 < num2: " + (num1 < num2));
        System.out.println("num1 > num2: " + (num1 > num2));
        System.out.println("num1 <= num2: " + (num1 <= num2));
        System.out.println("num1 >= num2: " + (num1 >= num2));
    }

    // Задание 4: Получение переполнения при арифметической операции
    private static void task4_OverflowExample() {
        // Переполнение для int
        System.out.println("Целочисленное переполнение:");
        int max = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE: " + max);
        System.out.println("max + 1: " + (max + 1));

        // Безопасный способ обнаружения переполнения
        try {
            int result = Math.addExact(max, 1);
            System.out.println("Безопасный результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Обнаружено переполнение при сложении!");
        }

        // Переполнение для вещественных чисел
        System.out.println("\nВещественное переполнение:");
        double huge = 1e308;
        System.out.println("huge: " + huge);
        System.out.println("huge * 2: " + (huge * 2));

        // Underflow для вещественных чисел
        System.out.println("\nВещественный underflow:");
        double tiny = Double.MIN_VALUE;
        System.out.println("tiny: " + tiny);
        System.out.println("tiny / 2: " + (tiny / 2));
    }
}
