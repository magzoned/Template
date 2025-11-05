import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.Math.abs;

public class SpecificClassA extends TemplateMethod {
    @Override
    protected int PrimitiveOperation1() {
        int[] arr = myArray.getArray();
        return Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);
    }

    @Override
    protected int PrimitiveOperation2() {
        int sum = 0;
        for (int v : myArray.getArray()) {
            if (Math.abs(v) % 2 == 1) sum += v;
        }
        return sum;
    }



}
