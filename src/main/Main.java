/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import Config.ConexionBD;
import View.Login.LoginFrame;
import javax.swing.SwingUtilities;


/**
 *
 * @author Axel Stanley
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {

            new LoginFrame()
                    .setVisible(true);
        });
        
        
    }
    
}
