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

    // 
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
        cases = Catalogue.creerFixes();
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
                if (cases[l][c] == null) {
                    cases[l][c] = mobiles.get(suivant);
                    suivant++;
                }
            }
        }
        libre = mobiles.get(suivant);
    }
    // Vérifie si deux cases voisines ontdes portes ouvertes face à face  // Explore toutes les cases accessibles depuis (ligne, colonne)

    public boolean sontReliees(int l1, int c1, int l2, int c2) {
        if (!estDansPlateau(l1, c1) || !estDansPlateau(l2, c2)) {
            return false;
        }
        int dl = l2 - l1;
        int dc = c2 - c1;
        int porteDepart;
        int porteArrivee;
        if (dl == -1 && dc == 0) {          // voisine au nord
            porteDepart = 0;
            porteArrivee = 2;
        } else if (dl == 1 && dc == 0) {    // voisine au sud
            porteDepart = 2;
            porteArrivee = 0;
        } else if (dl == 0 && dc == 1) {    // voisine à l'est
            porteDepart = 1;
            porteArrivee = 3;
        } else if (dl == 0 && dc == -1) {   // voisine à l'ouest
            porteDepart = 3;
            porteArrivee = 1;
        } else {
            return false;                   // diagonale ou même case
        }
        return cases[l1][c1].estOuverte(porteDepart)
                && cases[l2][c2].estOuverte(porteArrivee);
    }

    public boolean[][] casesAccessibles(int ligne, int colonne) {
        boolean[][] visite = new boolean[7][7];
        if (!estDansPlateau(ligne, colonne)) {
            return visite;
        }
        ArrayList<int[]> file = new ArrayList<>();
        visite[ligne][colonne] = true;      // l'origine est accessible (Rester)
        file.add(new int[]{ligne, colonne});
        int[] dl = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        while (!file.isEmpty()) {
            int[] courant = file.remove(0);
            for (int d = 0; d < 4; d++) {
                int l = courant[0] + dl[d];
                int c = courant[1] + dc[d];
                if (estDansPlateau(l, c) && !visite[l][c]
                        && sontReliees(courant[0], courant[1], l, c)) {
                    visite[l][c] = true;
                    file.add(new int[]{l, c});
                }
            }
        }
        return visite;
    }

    public boolean estInsertionGeometrique(String cote, int rang) {
        if (cote == null) {
            return false;
        }
        boolean coteValide = cote.equals("N") || cote.equals("E")
                || cote.equals("S") || cote.equals("O");
        boolean rangValide = rang == 1 || rang == 3 || rang == 5;
        return coteValide && rangValide;
    }

    public boolean decaler(String cote, int rang) {
        if (!estInsertionGeometrique(cote, rang)) {
            return false;                       // rien n'est modifié
        }
        Tuile sortante;
        if (cote.equals("N")) {                 // colonne, vers le bas
            sortante = cases[6][rang];
            for (int l = 6; l >= 1; l--) {
                cases[l][rang] = cases[l - 1][rang];
            }
            cases[0][rang] = libre;
        } else if (cote.equals("S")) {          // colonne, vers le haut
            sortante = cases[0][rang];
            for (int l = 0; l <= 5; l++) {
                cases[l][rang] = cases[l + 1][rang];
            }
            cases[6][rang] = libre;
        } else if (cote.equals("O")) {          // ligne, vers la droite
            sortante = cases[rang][6];
            for (int c = 6; c >= 1; c--) {
                cases[rang][c] = cases[rang][c - 1];
            }
            cases[rang][0] = libre;
        } else {                                // "E" : ligne, vers la gauche
            sortante = cases[rang][0];
            for (int c = 0; c <= 5; c++) {
                cases[rang][c] = cases[rang][c + 1];
            }
            cases[rang][6] = libre;
        }
        libre = sortante;
        return true;
    }
}
