class Mahasiswa {
    // Atribut
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Getter untuk ipk
    public double getIpk() {
        return ipk;
    }

    // Setter untuk ipk
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Getter untuk nim
    public String getNim() {
        return nim;
    }

    // Method untuk menampilkan info mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + String.format("%.2f", ipk));
    }

    // Method cek kelulusan
    public void cekKelulusan() {
        if (ipk >= 3.00) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Belum Lulus");
        }
    }

    // Method update ipk
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
        System.out.println("Data berhasil diperbarui!");
        System.out.println("\n=== Data Mahasiswa ===");
        tampilkanInfo();
        cekKelulusan();
    }
    
    // Method hitung predikat
    public void hitungPredikat() {
        if (ipk >= 3.75) {
            System.out.println("Predikat: Dengan Pujian");
        } else if (ipk >= 3.50) {
            System.out.println("Predikat: Sangat Memuaskan");
        } else if (ipk >= 3.00) {
            System.out.println("Predikat: Memuaskan");
        } else {
            System.out.println("Predikat: Perlu Perbaikan");
        }
    }
}