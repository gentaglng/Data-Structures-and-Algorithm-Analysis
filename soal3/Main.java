package soal3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // membuat array untuk menyimpan 5 objek mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Genta Galuh", "29202601", "Computer Science", 3.99);
        daftar[1] = new Mahasiswa("Eren Yeager", "29202602", "Data Science", 3.32);
        daftar[2] = new Mahasiswa("Mikasa Ackerman", "29202603", "Information Systems", 2.67);
        daftar[3] = new Mahasiswa("Armin Arlert", "29202604", "Business Analytics", 3.41);
        daftar[4] = new Mahasiswa("Historia Reiss", "29202605", "Business Management", 3.80);

        System.out.println("DATA MAHASISWA");
        System.out.println("-------------------------");

        // menampilkan semua data mahasiswa beserta predikatnya
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
        }

        // meminta nim mahasiswa yang ipknya mau diubah
        System.out.print("Masukkan NIM mahasiswa yang akan diupdate: ");
        String nimCari = input.nextLine();

        // mencari mahasiswa berdasarkan nim
        Mahasiswa dipilih = null;
        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i].getNim().equals(nimCari)) {
                dipilih = daftar[i];
            }
        }

        if (dipilih == null) {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan");
        } else {
            // koma diganti titik supaya input 3,5 atau 3.5 sama sama bisa
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = Double.parseDouble(input.nextLine().replace(",", "."));

            dipilih.updateIpk(ipkBaru);

            // menampilkan data mahasiswa setelah ipk diperbarui
            System.out.println();
            System.out.println("DATA SETELAH UPDATE");
            System.out.println("-------------------------");
            dipilih.tampilkanInfo();
        }

        input.close();
    }
}
