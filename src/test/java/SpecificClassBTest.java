import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecificClassBTest {
    @Test
    void testAlgorithmB() {
        MyArray arr = new MyArray();
        arr.setArray(new int[]{4, 3, 2, 1});

        SpecificClassB b = new SpecificClassB();
        b.setMyArray(arr);

        int result = b.templateMethod();

        int x = 1;
        int productEven = 4 * 2;
        assertEquals(3, result);
    }
}