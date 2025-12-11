/**
 * Демонструє роботу класу IntArray з різними стратегіями сортування.
 */
public class Main {
    public static void main(String[] args) {
        int[] numbers = {5, 1, 9, 3, 7};

        IntArray array = new IntArray(numbers);

        // Початковий масив
        System.out.println("Початковий набір чисел:");
        array.print();

        // Сортування за зростанням
        array.setStrategy(new BubbleSortStrategy());
        array.setAscending(true);

        System.out.println("Сортування за зростанням:");
        array.sort();
        array.print();

        // 2. Сортування за спаданням
        array.setStrategy(new SelectionSortStrategy());
        array.setAscending(false);

        System.out.println("Сортування за спаданням:");
        array.sort();
        array.print();

        // 3. Quick Sort — за зростанням
        array.setStrategy(new QuickSortStrategy());
        array.setAscending(true);

        System.out.println("Швидке сортування за зростанням:");
        array.sort();
        array.print();
    }
}
