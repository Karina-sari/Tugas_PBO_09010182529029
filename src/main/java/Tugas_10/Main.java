/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_10;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BukuAlamat buku = new BukuAlamat();

        int pilihan;

        do {

            System.out.println("\n===== MENU BUKU ALAMAT =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Semua Data");
            System.out.println("3. Hapus Data");
            System.out.println("4. Update Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.println("\n--- Tambah Data ---");

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Alamat: ");
                    String alamat = input.nextLine();

                    System.out.print("Nomor Telepon: ");
                    String nomorTelepon = input.nextLine();

                    System.out.print("E-Mail: ");
                    String email = input.nextLine();

                    EntryBukuAlamat data = new EntryBukuAlamat(
                            nama,
                            alamat,
                            nomorTelepon,
                            email
                    );

                    buku.tambahData(data);

                    break;

                case 2:

                    buku.tampilkanSemuaData();

                    break;

                case 3:

                    System.out.println("\n--- Hapus Data ---");

                    System.out.print("Masukkan nomor data yang ingin dihapus: ");
                    int nomorHapus = input.nextInt();

                    buku.hapusData(nomorHapus);

                    break;

                case 4:

                    System.out.println("\n--- Update Data ---");

                    System.out.print("Masukkan nomor data yang ingin diubah: ");
                    int nomorUpdate = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama baru: ");
                    String namaBaru = input.nextLine();

                    System.out.print("Alamat baru: ");
                    String alamatBaru = input.nextLine();

                    System.out.print("Nomor Telepon baru: ");
                    String nomorTeleponBaru = input.nextLine();

                    System.out.print("E-Mail baru: ");
                    String emailBaru = input.nextLine();

                    EntryBukuAlamat dataBaru = new EntryBukuAlamat(
                            namaBaru,
                            alamatBaru,
                            nomorTeleponBaru,
                            emailBaru
                    );

                    buku.updateData(nomorUpdate, dataBaru);

                    break;

                case 5:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 5);

        input.close();
    }
}