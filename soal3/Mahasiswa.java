package soal3;

public class Mahasiswa {

    // atribut mahasiswa
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // constructor untuk mengisi data mahasiswa saat objek dibuat
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    // getter untuk mengambil nilai ipk
    public double getIpk() {
        return ipk;
    }

    // setter untuk mengubah nilai ipk, hanya diterima jika nilainya 0 sampai 4
    public void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK harus di antara 0 sampai 4");
        }
    }

    // menentukan status kelulusan berdasarkan ipk
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    // menentukan predikat akademik, dicek dari ipk tertinggi dulu
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // memperbarui ipk dengan memanggil setter
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    // menampilkan data mahasiswa ke konsol
    public void tampilkanInfo() {
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("Jurusan     : " + jurusan);
        System.out.println("IPK         : " + ipk);
        System.out.println("Status      : " + cekKelulusan());
        System.out.println("Predikat    : " + hitungPredikat());
        System.out.println("-------------------------");
    }
}
