import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Queue queue = new Queue();
        Stack stack = new Stack();

        int pilih;

        do {

            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Masukkan Nomor Antrian : ");
                    String nomor = input.nextLine();

                    System.out.print("Masukkan Nama Pelanggan : ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan Total Belanja : ");
                    double total = input.nextDouble();
                    input.nextLine();

                    queue.enqueue(nomor, nama, total);

                    if (queue.size() < 5) {
                        System.out.println("Jumlah pelanggan saat ini : " + queue.size());
                        System.out.println("Minimal antrian adalah 5 pelanggan.");
                    }

                    break;

                case 2:

                    Node pelanggan = queue.dequeue();

                    if (pelanggan == null) {

                        System.out.println("Tidak ada pelanggan dalam antrian.");

                    } else {

                        System.out.println("\nMelayani pelanggan "
                                + pelanggan.nomorAntrian
                                + " (" + pelanggan.namaPelanggan + ")");

                        stack.push(pelanggan);

                        System.out.println("Transaksi disimpan ke riwayat.");
                    }

                    break;

                case 3:

                    queue.display();

                    break;

                case 4:

                    stack.display();

                    break;

                case 5:

                    System.out.println("Terima kasih.");

                    break;

                default:

                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilih != 5);

        input.close();
    }
}