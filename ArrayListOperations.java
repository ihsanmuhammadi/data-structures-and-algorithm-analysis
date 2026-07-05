import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    // Traversal
    public static void traversal(ArrayList<Integer> list) {
        System.out.println(list);
    }

    // Menambahkan elemen
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    // Menambahkan elemen pada indeks tertentu
    public static void add(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    // Menghapus elemen
    public static void remove(ArrayList<Integer> list, int value) {
        list.remove(Integer.valueOf(value));
    }

    // Mencari elemen
    public static int search(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    // Mengurutkan elemen
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}