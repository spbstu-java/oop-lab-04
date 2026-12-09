import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        System.out.println("Среднее [1, 2, 3] = " + StreamMethods.average(List.of(1, 2, 3)));
        System.out.println("Среднее пустого списка = " + StreamMethods.average(List.of()));

        System.out.println("Префикс и верхний регистр [cat, dog] = "
                + StreamMethods.prefixUpperCase(List.of("cat", "dog")));

        System.out.println("Квадраты уникальных [1, 2, 3, 2, 4, 1] = "
                + StreamMethods.squaresOfUnique(List.of(1, 2, 3, 2, 4, 1)));

        System.out.println("Последний элемент [10, 20, 30] = "
                + StreamMethods.lastElement(List.of(10, 20, 30)));
        Collection<String> empty = List.of();
        try {
            StreamMethods.lastElement(empty);
        } catch (NoSuchElementException exception) {
            System.out.println("Пустая коллекция: " + exception.getClass().getSimpleName()
                    + ": " + exception.getMessage());
        }

        System.out.println("Сумма чётных [1, 2, 3, 4, -2] = "
                + StreamMethods.sumOfEvens(new int[]{1, 2, 3, 4, -2}));
        System.out.println("Сумма чётных [1, 3, 5] = "
                + StreamMethods.sumOfEvens(new int[]{1, 3, 5}));

        System.out.println("Map первый символ -> остаток [cat, dog, cup, ] = "
                + StreamMethods.mapByFirstCharacter(List.of("cat", "dog", "cup", "")));
    }
}
