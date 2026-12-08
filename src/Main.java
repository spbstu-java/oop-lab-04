import java.util.List;

public final class Main {
    public static void main(String[] args) {
        System.out.println("Среднее значение — " + StreamTasks.average(List.of(1, 2, 4)).orElseThrow());
        System.out.println("Строки с префиксом — " + StreamTasks.uppercaseWithPrefix(List.of("cat", "Dog")));
        System.out.println("Квадраты неповторяющихся чисел — " + StreamTasks.uniqueSquares(List.of(2, 3, 2, 4)));
        System.out.println("Последний элемент — " + StreamTasks.lastElement(List.of("a", "b", "c")));
        System.out.println("Сумма чётных чисел — " + StreamTasks.sumEvenNumbers(new int[]{1, 2, 4, 7}));
        System.out.println("Строки по первому символу — " + StreamTasks.mapByFirstCharacter(List.of("apple", "banana")));
    }
}
