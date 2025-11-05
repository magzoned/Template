import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MyArray {
    private int[] array = new int[10];
    private int size = 0;


    public int getSize() {
        return size;
    }

    public int[] getArray() {
        return Arrays.copyOf(array, size);
    }

    public void setArray(int[] arr) {
        this.array = Arrays.copyOf(arr, arr.length);
        this.size = arr.length;
    }

    public void addNumber(int value) {
        if (size >= array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }
        array[size++] = value;
    }

    public void clear() {
        array = new int[10];
        size = 0;
    }
}
