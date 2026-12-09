package Task4;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("1. average([1, 2, 3, 4, 5]) = " + StreamUtils.average(List.of(1, 2, 3, 4, 5)));
        System.out.println("   average([]) = " + StreamUtils.average(List.of()));

        System.out.println("2. uppercaseWithPrefix = "
                + StreamUtils.uppercaseWithPrefix(List.of("hello", "world", "test")));

        System.out.println("3. squaresOfUnique([1, 2, 3, 2, 4]) = "
                + StreamUtils.squaresOfUnique(List.of(1, 2, 3, 2, 4)));

        System.out.println("4. lastElement([10, 20, 30]) = " + StreamUtils.lastElement(List.of(10, 20, 30)));
        try {
            StreamUtils.lastElement(List.of());
        } catch (java.util.NoSuchElementException e) {
            System.out.println("   lastElement([]) -> " + e);
        }

        System.out.println("5. sumOfEven([1, 2, 3, 4, 5, 6]) = " + StreamUtils.sumOfEven(new int[] {1, 2, 3, 4, 5, 6}));
        System.out.println("   sumOfEven([1, 3, 5]) = " + StreamUtils.sumOfEven(new int[] {1, 3, 5}));

        Map<String, String> map = StreamUtils.firstCharToRest(List.of("abc", "def", "apple", ""));
        System.out.println("6. firstCharToRest = " + map);
    }
}
