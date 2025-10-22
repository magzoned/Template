import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MyArray {
    private Scanner scanner = MyScanner.getMyScanner();
    private int size = 0;

    private int[] array = new int[10];
    public int getSize() {
        return size;
    }
    public int[] getArray(){
        return array;
    }
    public void setSize(int size){
        this.size = size;
    }

    public void addNumInArray(){
        System.out.println("Напишите (только целые числа), сколько чисел вы хотите добавить в массив: ");
        int count;
        try {
            count = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException ex) {
            System.out.println("Ошибка, введите целое число!");
            scanner.nextLine();
            return;
        }

        System.out.println("Введите " + count + " чисел:");

        for (int i = 0; i < count; i++) {
            // при необходимости расширяем массив
            if (size >= array.length) {
                array = Arrays.copyOf(array, array.length * 2);
            }

            try {
                array[size] = scanner.nextInt();
                size++;
            } catch (InputMismatchException ex) {
                System.out.println("Ошибка! Введите число повторно:");
                scanner.nextLine();
                i--; // повторить ввод того же числа
            }
        }

        System.out.println("Все числа успешно добавлены!");

    }

    public void clear(){
        array = new int[10];
        size = 0;
    }
}
