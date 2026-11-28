package soal1;

public class Mahasiswa {

    // atribut mahasiswa
    private String nama;
    private String nim;
    private String jurusan;
    double ipk; // ipk belum private, akan diubah di soal 2

    // constructor untuk mengisi data mahasiswa saat objek dibuat
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // menampilkan data mahasiswa ke konsol
    public void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("-------------------------");
    }
}
