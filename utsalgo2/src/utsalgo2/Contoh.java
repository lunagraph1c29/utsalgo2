package utsalgo2;

public class Contoh {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;
            
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] idBarang = {105, 101, 108, 103, 102};
        int cariId = 103;

        System.out.println("Sistem Inventaris Fotocopy Berkah");
        
        bubbleSort(idBarang);
        
        int posisi = binarySearch(idBarang, cariId);

        if (posisi != -1) {
            System.out.println("ID Barang " + cariId + " ditemukan pada urutan ke-" + (posisi + 1));
        } else {
            System.out.println("ID Barang tidak ditemukan.");
        }
    }
}