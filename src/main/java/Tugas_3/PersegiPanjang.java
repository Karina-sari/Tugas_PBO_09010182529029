/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author damgir
 */
public class PersegiPanjang extends BangunDatar {

    // Atribut khusus persegi panjang
    private final double panjang;
    private final double lebar;

    // Constructor
    public PersegiPanjang(double panjang, double lebar) {

        super("Persegi Panjang");

        this.panjang = panjang;
        this.lebar = lebar;
    }

    // Menghitung luas
    @Override
    public double luas() {
        return panjang * lebar;
    }

    // Menghitung keliling
    @Override
    public double keliling() {
        return 2 * (panjang + lebar);
    }
}