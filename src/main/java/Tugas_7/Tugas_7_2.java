/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tugas_7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author Ann Dwi Marjusalinah
 */
public class Tugas_7_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
BufferedReader dataIn =
            new BufferedReader(new InputStreamReader(System.in));

        int[] numbers = new int[10];

        try {

            // Memasukkan 10 nomor
            for (int i = 0; i < numbers.length; i++) {

                System.out.print(
                    "Masukkan nomor ke-" + (i + 1) + ": "
                );

                numbers[i] = Integer.parseInt(dataIn.readLine());
            }

            // Menentukan nomor terbesar
            int terbesar = numbers[0];

            for (int i = 1; i < numbers.length; i++) {

                if (numbers[i] > terbesar) {
                    terbesar = numbers[i];
                }
            }

            // Menampilkan hasil
            System.out.println();
            System.out.println(
                "Nomor terbesar = " + terbesar
            );

        } catch (IOException e) {

            System.out.println("Terjadi kesalahan input!");

        } catch (NumberFormatException e) {

            System.out.println("Input harus berupa angka!");
        }
    }
    
}
