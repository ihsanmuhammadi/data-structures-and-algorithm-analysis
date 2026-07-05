import java.util.ArrayList;

public class Comparison {

    public static void main(String[] args) {

        // Membuat Array dan ArrayList
        int[] array = new int[20];
        array[0] = 10;
        array[1] = 20;
        array[2] = 30;
        array[3] = 40;
        array[4] = 50;
        int size = 5;

        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.add(50);

        // Traversal
        System.out.print("Array Traversal: ");
        ArrayOperations.traversal(array, size);

        System.out.print("ArrayList Traversal: ");
        ArrayListOperations.traversal(arrayList);

        System.out.println();

        // Search
        long start = System.nanoTime();
        int arrayIndex = ArrayOperations.linearSearch(array, size, 30);
        long end = System.nanoTime();
        double arraySearchTime = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        int listIndex = ArrayListOperations.search(arrayList, 30);
        end = System.nanoTime();
        double listSearchTime = (end - start) / 1_000_000.0;

        System.out.println("Pencarian 30 dalam Array: Ditemukan di indeks " + arrayIndex);
        System.out.println("Pencarian 30 dalam ArrayList: Ditemukan di indeks " + listIndex);

        System.out.println();

        // Insert
        size = ArrayOperations.insert(array, size, 2, 25);
        ArrayListOperations.add(arrayList, 2, 25);

        System.out.print("Array setelah penyisipan elemen 25: ");
        ArrayOperations.traversal(array, size);

        System.out.println("ArrayList setelah penyisipan elemen 25: " + arrayList);

        System.out.println();

        // Execution Time
        System.out.printf("Waktu eksekusi pencarian pada Array: %.6f ms%n", arraySearchTime);
        System.out.printf("Waktu eksekusi pencarian pada ArrayList: %.6f ms%n", listSearchTime);

        performanceComparison();
    }

    // Perbandingan kinerja dengan jumlah elemen yang lebih besar
    public static void performanceComparison() {

        // Jumlah data yang akan diuji
        int n = 1000;

        // Membuat Array dan ArrayList
        int[] array = new int[n + 1];
        ArrayList<Integer> arrayList = new ArrayList<>();

        // Mengisi kedua struktur data dengan 1000 elemen
        for (int i = 0; i < n; i++) {
            array[i] = i;
            arrayList.add(i);
        }

        long start, end;

        /*
        * =====================================================
        * TRAVERSAL
        * Mengunjungi seluruh elemen satu per satu.
        * =====================================================
        */
        start = System.nanoTime();

        for (int i = 0; i < n; i++) {
            int temp = array[i];
        }

        end = System.nanoTime();
        double arrayTraversal = (end - start) / 1_000_000.0;

        start = System.nanoTime();

        for (Integer value : arrayList) {
            int temp = value;
        }

        end = System.nanoTime();
        double listTraversal = (end - start) / 1_000_000.0;

        /*
        * =====================================================
        * SEARCH
        * Mencari elemen bernilai 900.
        * =====================================================
        */
        start = System.nanoTime();
        ArrayOperations.linearSearch(array, n, 900);
        end = System.nanoTime();
        double arraySearch = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        arrayList.indexOf(900);
        end = System.nanoTime();
        double listSearch = (end - start) / 1_000_000.0;

        /*
        * =====================================================
        * INSERT
        * Menyisipkan nilai 9999 pada indeks ke-500.
        * =====================================================
        */
        start = System.nanoTime();
        ArrayOperations.insert(array, n, 500, 9999);
        end = System.nanoTime();
        double arrayInsert = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        arrayList.add(500, 9999);
        end = System.nanoTime();
        double listInsert = (end - start) / 1_000_000.0;

        /*
        * =====================================================
        * DELETE
        * Menghapus elemen pada indeks ke-500.
        * =====================================================
        */
        start = System.nanoTime();
        ArrayOperations.delete(array, n + 1, 500);
        end = System.nanoTime();
        double arrayDelete = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        arrayList.remove(500);
        end = System.nanoTime();
        double listDelete = (end - start) / 1_000_000.0;

        /*
        * =====================================================
        * MENAMPILKAN HASIL PERBANDINGAN
        * =====================================================
        */
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("PERBANDINGAN KINERJA ARRAY DAN ARRAYLIST (1000 ELEMEN)");
        System.out.println("==============================================================");

        System.out.printf("%-15s %-20s %-20s%n",
                "Operasi", "Array (ms)", "ArrayList (ms)");

        System.out.println("--------------------------------------------------------------");

        System.out.printf("%-15s %-20.6f %-20.6f%n",
                "Traversal", arrayTraversal, listTraversal);

        System.out.printf("%-15s %-20.6f %-20.6f%n",
                "Search", arraySearch, listSearch);

        System.out.printf("%-15s %-20.6f %-20.6f%n",
                "Insert", arrayInsert, listInsert);

        System.out.printf("%-15s %-20.6f %-20.6f%n",
                "Delete", arrayDelete, listDelete);
    }
}