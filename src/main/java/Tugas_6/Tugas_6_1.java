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
public class Tugas_6_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   BufferedReader dataIn = new BufferedReader(
            new InputStreamReader(System.in)
        );

        String input = "";
        int nilai1, nilai2, nilai3;
        double rataRata;

        try {
            System.out.print("Masukkan nilai pertama: ");
            input = dataIn.readLine();
            nilai1 = Integer.parseInt(input);

            System.out.print("Masukkan nilai kedua: ");
            input = dataIn.readLine();
            nilai2 = Integer.parseInt(input);

            System.out.print("Masukkan nilai ketiga: ");
            input = dataIn.readLine();
            nilai3 = Integer.parseInt(input);

            rataRata = (nilai1 + nilai2 + nilai3) / 3.0;

            System.out.println("Rata-rata = " + rataRata);

            if (rataRata >= 60) {
                System.out.println(":)");
            } else {
                System.out.println(":-(");
            }

        } catch (IOException e) {
            System.out.println("Error!");
        }
    }
    
}
