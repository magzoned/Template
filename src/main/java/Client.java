import java.util.InputMismatchException;
import java.util.Scanner;

public class Client {
    public static boolean flag = false;



    public static void main(String[] args) {
        Scanner scanner = MyScanner.getMyScanner();
        MyArray myArray = new MyArray();

        while (!flag) {
            System.out.println("\nЗдравствуйте! Вас приветствует шаблонный метод.");
            System.out.println("Выберите действие:");
            System.out.println("1. Выполнить алгоритм (SpecificClassA) — максимум и сумма нечётных элементов.");
            System.out.println("2. Выполнить алгоритм (SpecificClassB) — минимум и произведение чётных индексов.");
            System.out.println("3. Выйти из программы.");
            System.out.print("Ваш выбор: ");



            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException ex) {
                System.out.println("Ошибка: введите целое число!");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("Запуск шаблонного метода для SpecificClassA");
                    TemplateMethod classA = new SpecificClassA();
                    classA.templateMethod();  // весь алгоритм A выполняется здесь
                }
                case 2 -> {
                    System.out.println("Запуск шаблонного метода для SpecificClassB");
                    TemplateMethod classB = new SpecificClassB();
                    classB.templateMethod();  // весь алгоритм A выполняется здесь
                }

                case 3 -> {
                    System.out.println("Выход из программы...");
                    flag = true;
                }
                default -> System.out.println("Неверный ввод, введите корректный номер пункта!");
            }
        }


    }
}

