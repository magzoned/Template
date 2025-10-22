import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.Math.abs;

public class SpecificClassA extends TemplateMethod {
    @Override
    public  int PrimitiveOperation1(){
        System.out.println("Нахождение максимального элемента в массиве....");
        int max = Arrays.stream(myArray.getArray()).max().orElse(Integer.MIN_VALUE);
        System.out.printf("Максимальный элемент: [%d]\n", max);
        return max;
    }

    @Override
    protected int PrimitiveOperation2() {
        System.out.println("Частная операция 2: нахождение суммы нечётных элементов...");
        int sum = 0;
        int[] array = myArray.getArray();
        for (int v : array) {
            if (abs(v) % 2 != 0) sum += v;
        }
        System.out.printf("Сумма нечётных элементов: %d\n", sum);
        return sum;
    }



}
