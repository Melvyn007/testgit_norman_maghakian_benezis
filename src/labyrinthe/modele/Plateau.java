/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.modele;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
/**
 *
 * @author basti
 */
public class Plateau {
    private Tuile[][] cases;
    private Tuile libre;

    // Constructeur de test : conserve les références reçues
    public Plateau(Tuile[][] cases, Tuile libre) {
        this.cases = cases;
        this.libre = libre;
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < 7 && colonne >= 0 && colonne < 7;
    }

    public boolean estFixe(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne)) {
            return false;
        }
        return ligne % 2 == 0 && colonne % 2 == 0;
    }

    public Tuile getTuile(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne)) {
            return null;
        }
        return cases[ligne][colonne];
    }

    public Tuile getLibre() {
        return libre;
    }
    
}
