/**
 * Реалізує швидке сортування (Quick Sort) з підтримкою напрямку сортування.
 */
public class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        quickSort(data, 0, data.length - 1, ascending);
    }

    private void quickSort(int[] data, int low, int high, boolean ascending) {
        if (low < high) {
            int pivotIndex = partition(data, low, high, ascending);
            quickSort(data, low, pivotIndex - 1, ascending);
            quickSort(data, pivotIndex + 1, high, ascending);
        }
    }

    private int partition(int[] data, int low, int high, boolean ascending) {
        int pivot = data[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            boolean condition = ascending ? data[j] <= pivot : data[j] >= pivot;

            if (condition) {
                i++;
                int temp = data[i];
                data[i] = data[j];
                data[j] = temp;
            }
        }

        int temp = data[i + 1];
        data[i + 1] = data[high];
        data[high] = temp;

        return i + 1;
    }
}

