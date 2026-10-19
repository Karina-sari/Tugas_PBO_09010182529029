/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package UTS;

import java.util.Scanner;

public class MainBukuAlamat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BukuAlamat buku = new BukuAlamat();

        int pilihan;

        do {
            System.out.println("\n===== MENU BUKU ALAMAT =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Hapus Data");
            System.out.println("3. Tampilkan Semua Data");
            System.out.println("4. Update Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1: {
                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Alamat: ");
                    String alamat = input.nextLine();

                    System.out.print("Nomor Telepon: ");
                    String telepon = input.nextLine();

                    System.out.print("Email: ");
                    String email = input.nextLine();

                    EntryBukuAlamat data = new EntryBukuAlamat(
                            nama, alamat, telepon, email);

                    buku.tambahData(data);
                    break;
                }

                case 2: {
                    System.out.print("Nomor data yang dihapus: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    buku.hapusData(nomor);
                    break;
                }

                case 3:
                    buku.tampilkanSemuaData();
                    break;

                case 4: {
                    System.out.print("Nomor data yang diupdate: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama baru: ");
                    String nama = input.nextLine();

                    System.out.print("Alamat baru: ");
                    String alamat = input.nextLine();

                    System.out.print("Nomor Telepon baru: ");
                    String telepon = input.nextLine();

                    System.out.print("Email baru: ");
                    String email = input.nextLine();

                    EntryBukuAlamat dataBaru = new EntryBukuAlamat(
                            nama, alamat, telepon, email);

                    buku.updateData(nomor, dataBaru);
                    break;
                }

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        input.close();
    }
}

