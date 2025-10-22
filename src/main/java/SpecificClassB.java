import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SpecificClassB extends TemplateMethod {

    @Override
    public  int PrimitiveOperation1(){
        System.out.println("Находим минимальный элемент массива....");
        int[] actual = Arrays.copyOf(myArray.getArray(), myArray.getSize());
        int min = Arrays.stream(actual).min().orElse(Integer.MIN_VALUE);
        System.out.printf("Минимальный элемент: [%d]\n", min);
        return min;
    }

    @Override
    protected int PrimitiveOperation2() {
        System.out.println("Частная операция 2: произведение элементов с чётными индексами...");
        int[] array = Arrays.copyOf(myArray.getArray(), myArray.getSize());
        int product = 1;
        for (int i = 0; i < array.length; i += 2) {
            product *= array[i];
        }
        System.out.printf("Произведение элементов с чётными индексами: %d\n", product);
        return product;
    }
}
