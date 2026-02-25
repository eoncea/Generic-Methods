public class GenericUtils {

    // Methode zum Umdrehen des Arrays (In-place)
    public static <T> void reverse(T[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            // Elemente tauschen
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            // Zeiger bewegen
            left++;
            right--;
        }
    }

    // Methode zum Summieren (nur für Subklassen von Number)
    public static <T extends Number> double sum(T[] array) {
        double total = 0;
        for (T element : array) {
            // Nutze doubleValue(), da jede Number diese Methode besitzt
            total += element.doubleValue();
        }
        return total;
    }
}