import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Testing the reverse method with strings
        String[] namen = {"Anna", "Bob", "Clara", "David"};
        System.out.println("Original: " + Arrays.toString(namen));

        GenericUtils.reverse(namen);
        System.out.println("Umgedreht: " + Arrays.toString(namen));

        System.out.println("---");

        // Testing the sum method with integers
        Integer[] zahlen = {10, 20, 30, 40};
        double ergebnisInt = GenericUtils.sum(zahlen);
        System.out.println("Array: " + Arrays.toString(zahlen));
        System.out.println("Summe (Integer): " + ergebnisInt);

        // Testing the sum method with doubles
        Double[] werte = {1.5, 2.5, 3.0};
        double ergebnisDouble = GenericUtils.sum(werte);
        System.out.println("Array: " + Arrays.toString(werte));
        System.out.println("Summe (Double): " + ergebnisDouble);
    }
}