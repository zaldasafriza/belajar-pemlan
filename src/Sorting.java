import java.util.Arrays;

class SortSearch {

    int data[];
    int n;

    public SortSearch(int[] data) {
        this.data = data;
        this.n = data.length;
    }

    public void bubbleSort() {
        int z = 0;
        for (int j = n - 1; j > 0; j--) {
            System.out.print("Lintasan " + (++z) + " : ");
            for (int i = 0; i < j; i++) {
                if (data[i] > data[i + 1]) {
                    int temp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = temp;
                }
            }
            show();
        }
    }

    public void selectionSort() {
        System.out.println("\n=== Selection Sort ===");
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }
            // tukar posisi
            int temp = data[i];
            data[i] = data[minIndex];
            data[minIndex] = temp;

            System.out.print("Lintasan " + (i + 1) + " : ");
            show();
        }
    }

    public void insertionSort() {
        System.out.println("\n=== Insertion Sort ===");
        for (int i = 1; i < n; i++) {
            int key = data[i];
            int j = i - 1;

            // geser elemen yang lebih besar dari key ke kanan
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;

            System.out.print("Lintasan " + i + " : ");
            show();
        }
    }

    public void show() {
        System.out.println(Arrays.toString(data));
    }

}

public class Sorting {
    public static void main(String[] args) {
        int[] array = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        SortSearch ss = new SortSearch(array);

        System.out.println("Data Awal:");
        ss.show();

        System.out.println("\n=== Bubble Sort ===");
        ss.bubbleSort();

        // reset data agar urutan kembali acak sebelum sorting berikutnya
        int[] array2 = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        SortSearch ss2 = new SortSearch(array2);
        ss2.selectionSort();

        int[] array3 = {9, 2, 3, 4, 5, 6, 7, 8, 9};
        SortSearch ss3 = new SortSearch(array3);
        ss3.insertionSort();
    }
}
