import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SpecificClassB extends TemplateMethod {

    @Override
    protected int PrimitiveOperation1() {
        int[] arr = myArray.getArray();
        return Arrays.stream(arr).min().orElse(Integer.MAX_VALUE);
    }

    @Override
    protected int PrimitiveOperation2() {
        int[] arr = myArray.getArray();
        int product = 1;
        for (int i = 0; i < arr.length; i += 2) {
            product *= arr[i];
        }
        return product;
    }
}
