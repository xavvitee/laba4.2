/**
 * Підтримує зміну напрямку сортування шляхом перевірки логічної умови.
 */
public class SelectionSortStrategy implements SortStrategy {

    @Override
    public void sort(int[] data, boolean ascending) {
        int n = data.length;

        for (int i = 0; i < n - 1; i++) {
            int selectedIndex = i;

            for (int j = i + 1; j < n; j++) {
                boolean condition = ascending ? data[j] < data[selectedIndex] : data[j] > data[selectedIndex];

                if (condition) {
                    selectedIndex = j;
                }
            }

            int temp = data[i];
            data[i] = data[selectedIndex];
            data[selectedIndex] = temp;
        }
    }
}

