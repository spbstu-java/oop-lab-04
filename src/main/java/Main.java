
import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Integer> numbers =
                Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<String> strings =
                Arrays.asList("string", "spbstu", "asus");
        int[] array = {1, 2, 3, 4, 5, 6};

        System.out.println("1. Average: " +
                StreamTasks.average(numbers));

        System.out.println("2. Add prefix: " +
                StreamTasks.addPrefix(strings));

        System.out.println("3. Squares of unique: " +
                StreamTasks.uniqueSquares(numbers));

        System.out.println("4. Last elem: " +
                StreamTasks.lastElement(numbers));

        System.out.println("5. Even sum: " +
                StreamTasks.sumEven(array));

        System.out.println("6. Map: " +
                StreamTasks.stringsToMap(strings));
    }
}
