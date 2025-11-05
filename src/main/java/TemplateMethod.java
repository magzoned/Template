abstract class TemplateMethod {
    protected MyArray myArray;

    public void setMyArray(MyArray arr) {
        this.myArray = arr;
    }
    public final int templateMethod() {
        int x = PrimitiveOperation1();

        int[] array = myArray.getArray();
        for (int i = 0; i < array.length; i++) {
            array[i] -= x;
        }
        myArray.setArray(array);

        int result = PrimitiveOperation2();

        result *= x;

        return result;
    }
    protected abstract int PrimitiveOperation1();
    protected abstract int PrimitiveOperation2();
}
