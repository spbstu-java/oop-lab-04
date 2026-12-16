package lab04.src;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 3, 2, 4, 5, 5, 6);
        List<String> words = Arrays.asList("hello", "world", "привет");
        int[] array = {1, 2, 3, 4, 5, 6};
        List<String> mapWords = Arrays.asList("apple", "banana", "avocado", "cherry");

        System.out.println("1. Среднее " + numbers + ": \n" + 
            StreamUtils.average(numbers));

        System.out.println("\n2. Префикс и верхний регистр " + words + ": \n" + 
            StreamUtils.upperCaseWithPrefix(words));

        System.out.println("\n3. Квадраты уникальных элементов " + numbers + ": \n" + 
            StreamUtils.squaresOfUnique(numbers));

        System.out.println("\n4. Последний элемент " + words + ": \n" + 
            StreamUtils.getLast(words));
        
        try {
            StreamUtils.getLast(Collections.emptyList());
        } catch (NoSuchElementException e) {
            System.out.println("\nПустая коллекция: " + e.getMessage());
        }

        System.out.println("\n5. Сумма чётных " + Arrays.toString(array) + ": \n" + 
            StreamUtils.sumOfEvens(array));

        System.out.println("\n6. Строки в Map " + mapWords + ": \n" + 
            StreamUtils.stringsToMap(mapWords));
    }
}