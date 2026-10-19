/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package UTS;

public class BukuAlamat {

    // Array untuk menyimpan maksimal 100 kontak
    private EntryBukuAlamat[] daftarKontak =
            new EntryBukuAlamat[100];

    // 1. Method memasukkan data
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

    // 2. Method menghapus data berdasarkan nomor urut
    public void hapusData(int nomor) {
        int index = nomor - 1;

        if (index >= 0 && index < daftarKontak.length
                && daftarKontak[index] != null) {
            daftarKontak[index] = null;
            System.out.println("Data berhasil dihapus.");
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    // 3. Method menampilkan seluruh data
    public void tampilkanSemuaData() {
        boolean adaData = false;

        System.out.println("\n===== DAFTAR BUKU ALAMAT =====");

        for (int i = 0; i < daftarKontak.length; i++) {
            if (daftarKontak[i] != null) {
                adaData = true;

                System.out.println("\nNomor Data : " + (i + 1));
                System.out.println("Nama       : "
                        + daftarKontak[i].getNama());
                System.out.println("Alamat     : "
                        + daftarKontak[i].getAlamat());
                System.out.println("Nomor HP   : "
                        + daftarKontak[i].getNomorTelepon());
                System.out.println("Email      : "
                        + daftarKontak[i].getEmail());
            }
        }

        if (!adaData) {
            System.out.println("Buku alamat masih kosong.");
        }
    }

    // 4. Method memperbarui data
    public void updateData(int nomor, EntryBukuAlamat dataBaru) {
        int index = nomor - 1;

        if (index >= 0 && index < daftarKontak.length
                && daftarKontak[index] != null) {
            daftarKontak[index] = dataBaru;
            System.out.println("Data berhasil diperbarui.");
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }
}

