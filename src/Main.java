import java.util.List;
import java.util.function.Supplier;

public final class Main {
    public static void main(String[] args) {
        runExample("Среднее значение", () -> {
            var average = StreamTasks.average(List.of(1, 2, 4));
            return average.isPresent() ? Double.toString(average.getAsDouble()) : "Список пуст, среднего значения нет";
        });
        runExample("Среднее значение", () -> {
            var average = StreamTasks.average(List.of());
            return average.isPresent() ? Double.toString(average.getAsDouble()) : "Список пуст, среднего значения нет";
        });
        runExample("Строки с префиксом", () -> StreamTasks.uppercaseWithPrefix(List.of("cat", "Dog")));
        runExample("Строки с префиксом", () -> StreamTasks.uppercaseWithPrefix(List.of()));
        runExample("Квадраты неповторяющихся чисел", () -> StreamTasks.uniqueSquares(List.of(2, 3, 2, 4)));
        runExample("Последний элемент", () -> StreamTasks.lastElement(List.of("a", "b", "c")));
        runExample("Последний элемент", () -> StreamTasks.lastElement(List.of()));
        runExample("Сумма чётных чисел", () -> StreamTasks.sumEvenNumbers(new int[]{1, 2, 4, 7}));
        runExample("Сумма чётных чисел", () -> StreamTasks.sumEvenNumbers(new int[]{}));
        runExample("Строки по первому символу", () -> StreamTasks.mapByFirstCharacter(List.of("apple", "banana")));
    }

    private static void runExample(String label, Supplier<?> operation) {
        try {
            System.out.println(label + " - " + operation.get());
        } catch (RuntimeException exception) {
            System.err.println(label + " - ошибка. " + exception.getMessage());
        }
    }
}
