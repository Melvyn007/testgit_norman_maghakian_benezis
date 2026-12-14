/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.ihm;

/**
 *
 * @author thier
 */
public class MainGraphique {

    public static void main(String[] args) {
        boolean demo = java.util.Arrays.asList(args).contains("--demo");
        javax.swing.SwingUtilities.invokeLater(() -> {
            FenetreLabyrinthe f = new FenetreLabyrinthe(demo);
            f.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
