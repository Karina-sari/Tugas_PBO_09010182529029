/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tugas_5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author Ann Dwi Marjusalinah
 */
public class Tugas_5_1 {

    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {



        BufferedReader dataIn = new BufferedReader(

                new InputStreamReader(System.in));



        String word1 = "";

        String word2 = "";

        String word3 = "";



        try {

            System.out.print("Enter word1: ");

            word1 = dataIn.readLine();



            System.out.print("Enter word2: ");

            word2 = dataIn.readLine();



            System.out.print("Enter word3: ");

            word3 = dataIn.readLine();



        } catch (IOException e) {

            System.out.println("Error dalam membaca input.");

        }



        System.out.println(word1 + " " + word2 + " " + word3);

    }

    
}
