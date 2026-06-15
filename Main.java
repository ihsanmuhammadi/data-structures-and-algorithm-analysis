import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] daftar = new Mahasiswa[5];

        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        System.out.println("=== Data Mahasiswa ===");
        // Loop untuk menampilkan seluruh data mahasiswa
        for (Mahasiswa mhs : daftar) {
            mhs.tampilkanInfo();
            System.out.println();
        }

        // Inisialisasi scanner
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimInput = sc.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = sc.nextDouble();

        for (Mahasiswa mhs : daftar) {
            if (mhs.getNim().equals(nimInput)) {
                mhs.updateIpk(ipkBaru);
                break;
            }
        }

        sc.close();

        // Tampilkan hanya satu contoh mahasiswa
        System.out.println("=== Data Mahasiswa ===");
        daftar[2].tampilkanInfo();
        daftar[2].cekKelulusan();
        daftar[2].hitungPredikat();
    }
}
