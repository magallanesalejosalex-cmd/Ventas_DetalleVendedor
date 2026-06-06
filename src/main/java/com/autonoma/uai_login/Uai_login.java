/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.autonoma.uai_login;

import VistaVentas.frmPrincipal;
import VistaVentas.frmlogin;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alex Magallanes
 */
public class Uai_login {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        // Usando la buena práctica con SwingUtilities
        SwingUtilities.invokeLater(() -> {
            // Suponiendo que tienes una clase llamada frmLogin
            frmlogin login = new frmlogin();
            login.setVisible(true);
        });

    }
}
