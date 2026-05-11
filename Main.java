import java.util.Arrays;
import java.util.Scanner;

public class Main  {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("ПРАКТИЧЕСКАЯ РАБОТА №1");

        // Задание 3
        System.out.println("\nЗАДАНИЕ 3. Массив через инициализацию, сумма и среднее через for");

        int[] array = {5, 10, 15, 20, 25};

        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }

        double average = (double) sum / array.length;

        System.out.println("Массив: " + Arrays.toString(array));
        System.out.println("Сумма элементов массива: " + sum);
        System.out.println("Среднее арифметическое: " + average);


        // Задание 4
        System.out.println("\nЗАДАНИЕ 4. Ввод массива с клавиатуры, сумма, максимум и минимум");

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] userArray = new int[size];

        System.out.println("Введите элементы массива:");
        for (int i = 0; i < userArray.length; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            userArray[i] = scanner.nextInt();
        }

        int sumWhile = 0;
        int max = userArray[0];
        int min = userArray[0];

        int i = 0;
        while (i < userArray.length) {
            sumWhile += userArray[i];

            if (userArray[i] > max) {
                max = userArray[i];
            }

            if (userArray[i] < min) {
                min = userArray[i];
            }

            i++;
        }

        int sumDoWhile = 0;
        int j = 0;

        do {
            sumDoWhile += userArray[j];
            j++;
        } while (j < userArray.length);

        System.out.println("Введенный массив: " + Arrays.toString(userArray));
        System.out.println("Сумма элементов через while: " + sumWhile);
        System.out.println("Сумма элементов через do while: " + sumDoWhile);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);


        // Задание 5
        System.out.println("\nЗАДАНИЕ 5. Аргументы командной строки");

        if (args.length == 0) {
            System.out.println("Аргументы командной строки не переданы.");
        } else {
            for (int k = 0; k < args.length; k++) {
                System.out.println("Аргумент " + (k + 1) + ": " + args[k]);
            }
        }


        // Задание 6
        System.out.println("\nЗАДАНИЕ 6. Первые 10 чисел гармонического ряда");

        for (int n = 1; n <= 10; n++) {
            double value = 1.0 / n;
            System.out.printf("1/%d = %.4f%n", n, value);
        }


        // Задание 7
        System.out.println("\nЗАДАНИЕ 7. Факториал числа");

        System.out.print("Введите число для вычисления факториала: ");
        int number = scanner.nextInt();

        int factorialResult = factorial(number);

        System.out.println("Факториал числа " + number + " = " + factorialResult);

        scanner.close();
    }

    public static int factorial(int number) {
        int result = 1;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }
}