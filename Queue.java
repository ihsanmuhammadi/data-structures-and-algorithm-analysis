// Class Queue untuk antrian pelanggan
public class Queue {

    private Node front;
    private Node rear;
    private int jumlah;

    // Menambah pelanggan ke antrian
    public boolean enqueue(String nomor, String nama, double total) {

        if (jumlah >= 5) {
            System.out.println("Antrian penuh (maksimal 5 pelanggan).");
            return false;
        }

        Node baru = new Node(nomor, nama, total);

        if (front == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }

        jumlah++;
        System.out.println("Data pelanggan ditambahkan ke antrian!");
        return true;
    }

    // Mengambil pelanggan pertama
    public Node dequeue() {

        if (front == null) {
            return null;
        }

        Node temp = front;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        temp.next = null;
        jumlah--;

        return temp;
    }

    // Menampilkan isi antrian
    public void display() {

        if (front == null) {
            System.out.println("Antrian kosong.");
            return;
        }

        Node current = front;

        System.out.println("\n===== ANTRIAN PELANGGAN =====");

        while (current != null) {

            System.out.println(
                    "No : " + current.nomorAntrian +
                    " | Nama : " + current.namaPelanggan +
                    " | Total : Rp" + current.totalBelanja);

            current = current.next;
        }

        System.out.println("-----------------------------");
        System.out.println("Jumlah Antrian : " + jumlah);
    }

    public int size() {
        return jumlah;
    }
}