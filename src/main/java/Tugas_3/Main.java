/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author damgir
 */

public class Main {

    public static void main(String[] args) {

        // Membuat objek segitiga sama kaki
        SegitigaSamaKaki segitiga = new SegitigaSamaKaki(
                10, 8, 9
        );

        // Membuat objek persegi panjang
        PersegiPanjang persegiPanjang = new PersegiPanjang(
                12, 5
        );

        // Membuat objek lingkaran
        Lingkaran lingkaran = new Lingkaran(
                7
        );

        // Menampilkan hasil segitiga
        System.out.println("===== SEGITIGA SAMA KAKI =====");
        System.out.println("Nama     : " + segitiga.getNama());
        System.out.println("Luas     : " + segitiga.luas());
        System.out.println("Keliling : " + segitiga.keliling());

        // Menampilkan hasil persegi panjang
        System.out.println("\n===== PERSEGI PANJANG =====");
        System.out.println("Nama     : " + persegiPanjang.getNama());
        System.out.println("Luas     : " + persegiPanjang.luas());
        System.out.println("Keliling : " + persegiPanjang.keliling());

        // Menampilkan hasil lingkaran
        System.out.println("\n===== LINGKARAN =====");
        System.out.println("Nama     : " + lingkaran.getNama());
        System.out.println("Luas     : " + lingkaran.luas());
        System.out.println("Keliling : " + lingkaran.keliling());
    }
}
