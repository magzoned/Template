abstract class TemplateMethod {
    protected MyArray myArray = new MyArray();

    public final void templateMethod(){
        myArray.addNumInArray();

        int x = PrimitiveOperation1();

        int[] arr = myArray.getArray();
        int size = myArray.getSize();
        for (int i = 0; i < size; i++) {
            arr[i] -= x;
            System.out.printf("Элемент [%d] после вычитания: %d\n", i, arr[i]);
        }

        int result = PrimitiveOperation2();

        result *= x;

        System.out.println("Результат: " + result);
    }

    protected abstract int PrimitiveOperation1();
    protected abstract int PrimitiveOperation2();
}
