/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author damgir
 */

public class SegitigaSamaKaki extends BangunDatar {

    // Atribut khusus segitiga sama kaki
    private final double alas;
    private final double tinggi;
    private final double sisiMiring;

    // Constructor
    public SegitigaSamaKaki(double alas, double tinggi, double sisiMiring) {

        super("Segitiga Sama Kaki");

        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiMiring = sisiMiring;
    }

    // Menghitung luas

    /**
     *
     * @return
     */
    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    // Menghitung keliling
    @Override
    public double keliling() {
        return alas + (2 * sisiMiring);
    }
}