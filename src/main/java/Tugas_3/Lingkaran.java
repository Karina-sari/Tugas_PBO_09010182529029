/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author damgir
 */
public class Lingkaran extends BangunDatar {

    // Atribut khusus lingkaran
    private final double jariJari;

    // Constructor
    public Lingkaran(double jariJari) {

        super("Lingkaran");

        this.jariJari = jariJari;
    }

    // Menghitung luas
    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    // Menghitung keliling
    @Override
    public double keliling() {
        return 2 * Math.PI * jariJari;
    }
}
