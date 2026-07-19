// Class Stack untuk riwayat transaksi
public class Stack {

    private Node top;

    // Menyimpan transaksi ke stack
    public void push(Node data) {

        Node baru = new Node(
                data.nomorAntrian,
                data.namaPelanggan,
                data.totalBelanja);

        baru.next = top;
        top = baru;
    }

    // Menampilkan riwayat transaksi
    public void display() {

        if (top == null) {
            System.out.println("Belum ada riwayat transaksi.");
            return;
        }

        Node current = top;

        System.out.println("\n===== RIWAYAT TRANSAKSI =====");

        while (current != null) {

            System.out.println(
                    "No : " + current.nomorAntrian +
                    " | Nama : " + current.namaPelanggan +
                    " | Total : Rp" + current.totalBelanja);

            current = current.next;
        }
    }
}