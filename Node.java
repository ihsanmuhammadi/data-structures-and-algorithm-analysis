// Class Node untuk menyimpan data pelanggan
public class Node {

    String nomorAntrian;
    String namaPelanggan;
    double totalBelanja;

    Node next;

    // Constructor
    public Node(String nomorAntrian, String namaPelanggan, double totalBelanja) {
        this.nomorAntrian = nomorAntrian;
        this.namaPelanggan = namaPelanggan;
        this.totalBelanja = totalBelanja;
        this.next = null;
    }
}