class LinkedList {
    Node head;
    
    // Menambahkan buku di akhir list
    public void tambahBuku(String kodeBuku, String judul, String penulis) {
        Node newNode = new Node(kodeBuku, judul, penulis);

        if (head == null) {
            head = newNode; // Jika linked list kosong, node baru menjadi head
        } else {
            Node current = head;
            while (current.next != null) { // Menelusuri hingga node terakhir
                current = current.next;
            }
            current.next = newNode; // Node terakhir menunjuk ke node baru
        }
    }

    // Menghapus buku terakhir (Pop)
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
            System.out.println("Data buku terakhir berhasil dihapus.");
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
        System.out.println("Data buku terakhir berhasil dihapus.");
    }

    // Mencari buku berdasarkan kode
    public void cariBuku(String kode) {
        Node current = head;
        while (current != null) {
            if (current.kodeBuku.equalsIgnoreCase(kode)) {
                System.out.println("\n===== DATA DITEMUKAN =====");
                System.out.println("Kode Buku : " + current.kodeBuku);
                System.out.println("Judul     : " + current.judul);
                System.out.println("Penulis   : " + current.penulis);
                return;
            }

            current = current.next;
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // Menampilkan seluruh buku
    public void tampilSemua() {
        if (head == null) {
            System.out.println("Belum ada data buku.");
            return;
        }

        Node current = head;
        int nomor = 1;
        int total = 0;

        System.out.println("\n===== DAFTAR BUKU =====");
        while (current != null) {
            System.out.println(nomor + ". Kode : " + current.kodeBuku
                    + " | Judul : " + current.judul
                    + " | Penulis : " + current.penulis);
            nomor++;
            total++;
            current = current.next;
        }

        System.out.println("Total Buku : " + total);
    }

    // Menghitung jumlah data
    public int jumlahData() {

        int total = 0;

        Node current = head;

        while (current != null) {
            total++;
            current = current.next;
        }

        return total;
    }
}