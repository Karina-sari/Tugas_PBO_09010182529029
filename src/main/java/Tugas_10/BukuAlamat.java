/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Tugas_10;

public class BukuAlamat {

    // Menyimpan maksimal 100 data kontak
    private EntryBukuAlamat[] daftarKontak = new EntryBukuAlamat[100];

    // Menambahkan data
    public void tambahData(EntryBukuAlamat data) {

        for (int i = 0; i < daftarKontak.length; i++) {

            if (daftarKontak[i] == null) {
                daftarKontak[i] = data;

                System.out.println("Data berhasil ditambahkan.");
                return;
            }
        }

        System.out.println("Buku alamat sudah penuh.");
    }

    // Menampilkan seluruh data
    public void tampilkanSemuaData() {

        boolean adaData = false;

        System.out.println("\n===== DAFTAR BUKU ALAMAT =====");

        for (int i = 0; i < daftarKontak.length; i++) {

            if (daftarKontak[i] != null) {

                adaData = true;

                System.out.println("\nData ke-" + (i + 1));
                System.out.println("Nama          : " + daftarKontak[i].getNama());
                System.out.println("Alamat        : " + daftarKontak[i].getAlamat());
                System.out.println("Nomor Telepon : " + daftarKontak[i].getNomorTelepon());
                System.out.println("E-Mail        : " + daftarKontak[i].getEmail());
            }
        }

        if (!adaData) {
            System.out.println("Buku alamat masih kosong.");
        }

        System.out.println("==============================");
    }

    // Menghapus data berdasarkan nomor data
    public void hapusData(int nomorData) {

        int indeks = nomorData - 1;

        if (indeks >= 0
                && indeks < daftarKontak.length
                && daftarKontak[indeks] != null) {

            daftarKontak[indeks] = null;

            System.out.println("Data berhasil dihapus.");

        } else {

            System.out.println("Data tidak ditemukan.");
        }
    }

    // Mengubah / update data
    public void updateData(int nomorData, EntryBukuAlamat dataBaru) {

        int indeks = nomorData - 1;

        if (indeks >= 0
                && indeks < daftarKontak.length
                && daftarKontak[indeks] != null) {

            daftarKontak[indeks] = dataBaru;

            System.out.println("Data berhasil diperbarui.");

        } else {

            System.out.println("Data tidak ditemukan.");
        }
    }
}