public class Main {

    public static <T> void swap(T[] array, int index1, int index2) {
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Integer[] numbers = {1, 2, 3, 4};
        swap(numbers, 0, 2);
        printArray(numbers);

        Double[] values = {1.5, 2.5, 3.5};
        swap(values, 1, 2);
        printArray(values);

        String[] words = {"apple", "banana", "orange"};
        swap(words, 0, 1);
        printArray(words);
    }
}