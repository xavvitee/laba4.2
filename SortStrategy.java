/**
 * Визначає базовий метод sort(), який реалізують усі конкретні алгоритми.
 */
public interface SortStrategy {
    /**
     * Виконує сортування масиву відповідно до вибраного алгоритму.
     */
    void sort(int[] data, boolean ascending);
}
