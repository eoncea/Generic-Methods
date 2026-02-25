public class GenericUtils {

    // Method for reversing the array  (In-place)
    public static <T> void reverse(T[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            // Swap elements
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            // Move pointer
            left++;
            right--;
        }
    }

    // Method for summing
    public static <T extends Number> double sum(T[] array) {
        double total = 0;
        for (T element : array) {
            // Use doubleValue(), since every Number has this method
            total += element.doubleValue();
        }
        return total;
    }
}