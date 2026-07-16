import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedList daftarBuku = new LinkedList();
        int pilihan;

        do {
            System.out.println("\n===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu : ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    String kode;
                    // Validasi kode maksimal 5 karakter
                    while (true) {
                        System.out.println();
                        System.out.print("Masukkan Kode Buku: ");
                        kode = input.nextLine();

                        if (kode.length() <= 5) {
                            break;
                        }
                        System.out.println("Kode buku maksimal 5 karakter.");
                    }

                    System.out.print("Masukkan Judul: ");
                    String judul = input.nextLine();

                    System.out.print("Masukkan Penulis: ");
                    String penulis = input.nextLine();
                    daftarBuku.tambahBuku(kode, judul, penulis);

                    System.out.println("Data berhasil ditambahkan.");
                    // Validasi minimal 5 data
                    if (daftarBuku.jumlahData() < 5) {
                        System.out.println("Jumlah data saat ini : "
                                + daftarBuku.jumlahData());
                        System.out.println("Minimal data buku adalah 5.");
                    }
                    break;
                case 2:
                    daftarBuku.hapusBuku();
                    break;
                case 3:
                    System.out.print("Masukkan Kode Buku : ");
                    String cari = input.nextLine();

                    daftarBuku.cariBuku(cari);
                    break;
                case 4:
                    daftarBuku.tampilSemua();
                    break;
                case 5:
                    System.out.println("Terima kasih telah menggunakan program.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (pilihan != 5);

        input.close();
    }
}
