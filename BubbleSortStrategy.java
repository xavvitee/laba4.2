/**
 * Реалізує алгоритм бульбашкового сортування.
 */
public class BubbleSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                boolean condition = ascending ? data[j] > data[j + 1] : data[j] < data[j + 1];

                if (condition) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }
}

