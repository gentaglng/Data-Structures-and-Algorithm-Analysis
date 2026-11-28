package soal1;

public class Main {

    public static void main(String[] args) {

        // membuat array untuk menyimpan 5 objek mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Genta Galuh", "29202601", "Computer Science", 3.99);
        daftar[1] = new Mahasiswa("Eren Yeager", "29202602", "Data Science", 3.32);
        daftar[2] = new Mahasiswa("Mikasa Ackerman", "29202603", "Information Systems", 2.67);
        daftar[3] = new Mahasiswa("Armin Arlert", "29202604", "Business Analytics", 3.41);
        daftar[4] = new Mahasiswa("Historia Reiss", "29202605", "Business Management", 3.80);

        System.out.println("DATA MAHASISWA");
        System.out.println("-------------------------");

        // menampilkan semua data mahasiswa dengan perulangan
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
        }
    }
}
