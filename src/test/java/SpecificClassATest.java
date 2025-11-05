
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecificClassATest {
    @Test
    void testAlgorithmA() {
        MyArray arr = new MyArray();
        arr.setArray(new int[]{3, 5, -2, 7});

        SpecificClassA a = new SpecificClassA();
        a.setMyArray(arr);

        int result = a.templateMethod();

        assertEquals(-63, result);
    }
}