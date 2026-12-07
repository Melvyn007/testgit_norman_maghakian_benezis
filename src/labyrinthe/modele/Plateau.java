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
        // Vérifie si deux cases voisines ont des portes ouvertes face à face
    public boolean sontReliees(int l1, int c1, int l2, int c2) {
        if (!estDansPlateau(l1, c1) || !estDansPlateau(l2, c2)) {
            return false;
        }
        Tuile t1 = getTuile(l1, c1);
        Tuile t2 = getTuile(l2, c2);
        if (t1 == null || t2 == null) {
            return false;
        }
        
        // Directions : 0 = Nord, 1 = Est, 2 = Sud, 3 = Ouest
        if (l2 == l1 - 1 && c2 == c1) { // Voisin du Nord
            return t1.estOuverte(0) && t2.estOuverte(2);
        }
        if (l2 == l1 + 1 && c2 == c1) { // Voisin du Sud
            return t1.estOuverte(2) && t2.estOuverte(0);
        }
        if (l2 == l1 && c2 == c1 + 1) { // Voisin de l'Est
            return t1.estOuverte(1) && t2.estOuverte(3);
        }
        if (l2 == l1 && c2 == c1 - 1) { // Voisin de l'Ouest
            return t1.estOuverte(3) && t2.estOuverte(1);
        }
        return false; // Pas voisines (diagonale ou trop loin)
    }

    // Explore toutes les cases accessibles depuis (ligne, colonne)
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

}
