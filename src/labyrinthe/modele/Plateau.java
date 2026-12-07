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
        public Plateau(Random hasard) {
        cases = Catalogue.creerFixes();                  // 16 fixes, le reste est null
        ArrayList<Tuile> mobiles = Catalogue.creerMobiles();
        Collections.shuffle(mobiles, hasard);
        for (Tuile t : mobiles) {
            int quarts = hasard.nextInt(4);
            for (int i = 0; i < quarts; i++) {
                t.tournerHoraire();
            }
        }
        int suivant = 0;
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                if (cases[l][c] == null) {               // seulement les emplacements libres
                    cases[l][c] = mobiles.get(suivant);
                    suivant++;
                }
            }
        }
        libre = mobiles.get(suivant);                    // la 34e tuile reste hors plateau
    }
    
}
