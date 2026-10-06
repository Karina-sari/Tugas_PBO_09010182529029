/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author damgir
 */
public abstract class BangunDatar {
    // Atribut
    protected String nama;

    // Constructor
    public BangunDatar(String nama) {
        this.nama = nama;
    }

    // Accessor / Getter
    public String getNama() {
        return nama;
    }

    // Method untuk menghitung luas
    public abstract double luas();

    // Method untuk menghitung keliling
    public abstract double keliling();
}
