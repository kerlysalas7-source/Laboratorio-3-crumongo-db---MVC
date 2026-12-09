/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Frameejemplo;

import javax.swing.JFrame;
import javax.swing.JMenuBar;

/**
 *
 * @author PC
 */
public class EjemploJframe {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame ventana = new JFrame( "Titulo Frame" );
        ventana.setVisible(true);
        
        JMenuBar cyanMenuBar = new JMenuBar();
        ventana.setJMenuBar(cyanMenuBar);
        ventana.setSize( 220, 100 );
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
