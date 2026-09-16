/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tugas_6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author Ann Dwi Marjusalinah
 */
public class Tugas_6_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
BufferedReader dataIn = new BufferedReader(
            new InputStreamReader(System.in)
        );

        try {
            System.out.print("Masukkan bilangan: ");
            int bilangan = Integer.parseInt(dataIn.readLine());

            System.out.print("Masukkan pangkat: ");
            int pangkat = Integer.parseInt(dataIn.readLine());

            int hasil = 1;
            int i = 1;

            while (i <= pangkat) {
                hasil = hasil * bilangan;
                i++;
            }

            System.out.println(
                bilangan + " pangkat " + pangkat + " = " + hasil
            );

        } catch (IOException e) {
            System.out.println("Error!");
        }
    }
    
}
