/**
 * Клас-обгортка для масиву цілих чисел з підтримкою динамічної зміни алгоритму та напрямку сортування.
 */
public class IntArray {
    private int[] data;
    private SortStrategy strategy;
    private boolean ascending;

    /**
     * Створює новий об’єкт IntArray.
     */
    public IntArray(int[] data) {
        this.data = data;
    }
    /**
     * Встановлює поточну стратегію сортування.
     */
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Встановлює напрямок сортування.
     */
    public void setAscending(boolean ascending) {
        this.ascending = ascending;
    }
    /**
     * Виконує сортування масиву згідно з поточною стратегією.
     * Якщо стратегія не встановлена — виводить попередження.
     */
    public void sort() {
        if (strategy == null) {
            System.out.println("Стратегія сортування не встановлена!");
            return;
        }
        strategy.sort(data, ascending);
    }

    /**
     * Виводить масив на екран у поточному стані.
     */
    public void print() {
        for (int value : data) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
