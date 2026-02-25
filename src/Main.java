import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Test der reverse-Methode mit Strings
        String[] namen = {"Anna", "Bob", "Clara", "David"};
        System.out.println("Original: " + Arrays.toString(namen));

        GenericUtils.reverse(namen);
        System.out.println("Umgedreht: " + Arrays.toString(namen));

        System.out.println("---");

        // Test der sum-Methode mit Integern
        Integer[] zahlen = {10, 20, 30, 40};
        double ergebnisInt = GenericUtils.sum(zahlen);
        System.out.println("Array: " + Arrays.toString(zahlen));
        System.out.println("Summe (Integer): " + ergebnisInt);

        // Test der sum-Methode mit Doubles
        Double[] werte = {1.5, 2.5, 3.0};
        double ergebnisDouble = GenericUtils.sum(werte);
        System.out.println("Array: " + Arrays.toString(werte));
        System.out.println("Summe (Double): " + ergebnisDouble);
    }
}