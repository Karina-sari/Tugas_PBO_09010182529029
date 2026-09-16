/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tugas_5;

import javax.swing.JOptionPane;

/**
 *
 * @author Ann Dwi Marjusalinah
 */
public class Tugas_5_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String word1 = JOptionPane.showInputDialog("Enter word1:");
        String word2 = JOptionPane.showInputDialog("Enter word2:");
        String word3 = JOptionPane.showInputDialog("Enter word3:");

        String message = word1 + " " + word2 + " " + word3;

        JOptionPane.showMessageDialog(null, message);
    }
    
}
