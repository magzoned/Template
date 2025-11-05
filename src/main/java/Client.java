import java.util.InputMismatchException;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        Scanner scanner = MyScanner.getMyScanner();


        while (true) {
            System.out.println("\nЗдравствуйте! Вас приветствует шаблонный метод.");
            System.out.println("Выберите действие:");
            System.out.println("1. Выполнить алгоритм (SpecificClassA) — максимум и сумма нечётных элементов.");
            System.out.println("2. Выполнить алгоритм (SpecificClassB) — минимум и произведение чётных индексов.");
            System.out.println("3. Выйти из программы.");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();

            if (choice == 3) break;

            System.out.print("Сколько чисел хотите ввести? ");
            int count = scanner.nextInt();

            MyArray arr = new MyArray();
            System.out.println("Введите числа:");

            for (int i = 0; i < count; i++) {
                arr.addNumber(scanner.nextInt());
            }

            TemplateMethod algorithm;

            if (choice == 1) algorithm = new SpecificClassA();

            else algorithm = new SpecificClassB();

            algorithm.setMyArray(arr);

            int result = algorithm.templateMethod();
            System.out.println("Результат: " + result);

        }


    }
}

