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
        // Vérifie si deux cases voisines ont des portes ouvertes face à face  // Explore toutes les cases accessibles depuis (ligne, colonne)
    public boolean[][] casesAccessibles(int ligne, int colonne) {
        boolean[][] visite = new boolean[7][7]; // Tout est à false au départ
        if (!estDansPlateau(ligne, colonne)) {
            return visite;
        }
        
        // Liste des cases à explorer (chaque élément est un tableau {ligne, colonne})
        ArrayList<int[]> file = new ArrayList<>();
        
        visite[ligne][colonne] = true; // La case de départ est toujours accessible
        file.add(new int[]{ligne, colonne});

        // Les 4 déplacements possibles : Haut, Bas, Gauche, Droite
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!file.isEmpty()) {
            // On prend la première case en attente
            int[] courante = file.remove(0);
            int l = courante[0];
            int c = courante[1];

            // On regarde ses 4 voisins
            for (int[] dir : directions) {
                int vl = l + dir[0];
                int vc = c + dir[1];
                
                // Si le voisin est dans le plateau, pas encore visité, et relié par un couloir :
                if (estDansPlateau(vl, vc) && !visite[vl][vc] && sontReliees(l, c, vl, vc)) {
                    visite[vl][vc] = true;
                    file.add(new int[]{vl, vc});
                }
            }
        }
        return visite;
    }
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

}
