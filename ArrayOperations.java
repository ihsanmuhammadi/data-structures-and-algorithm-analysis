public class ArrayOperations {

    // Traversal
    public static void traversal(int[] arr, int size) {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]);
            if (i < size - 1)
                System.out.print(", ");
        }
        System.out.println("]");
    }

    // Linear Search
    public static int linearSearch(int[] arr, int size, int target) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == target)
                return i;
        }
        return -1;
    }

    // Binary Search (array harus terurut)
    public static int binarySearch(int[] arr, int size, int target) {
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }

    // Insert/penambahan elemen pada indeks tertentu
    public static int insert(int[] arr, int size, int index, int value) {

        if (size >= arr.length)
            return size;

        System.arraycopy(arr, index, arr, index + 1, size - index);

        arr[index] = value;

        return size + 1;
    }

    // Delete/penghapusan elemen pada indeks tertentu
    public static int delete(int[] arr, int size, int index) {

        if (index < 0 || index >= size)
            return size;

        System.arraycopy(arr, index + 1, arr, index, size - index - 1);

        return size - 1;
    }
}