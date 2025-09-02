package HomeTask1;

public class Main {

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.print("Integer array: ");
        printArray(intArray);

        String[] strArray = {"Anderson", "Asensio", "Leroy"};
        System.out.print("String array: ");
        printArray(strArray);

        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4};
        System.out.print("Double array: ");
        printArray(doubleArray);
    }
}
