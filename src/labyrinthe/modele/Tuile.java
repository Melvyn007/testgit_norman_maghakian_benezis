/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.modele;

/**
 *
 * @author basti
 */

public class Tuile {

    private String identifiant;
    private String forme;          // "I", "L" ou "T"
    private String ouverturesBase; // lettres parmi "NESO"
    private String objectif;       // "" si aucun objectif
    private boolean fixe;
    private String image;          // chemin de ressource absolu
    private int rotation;          // 0, 1, 2 ou 3 quarts de tour

    public Tuile(String identifiant, String forme,
                 String ouverturesBase, String objectif,
                 boolean fixe, String image) {
        this.identifiant = identifiant;
        this.forme = forme;
        this.ouverturesBase = ouverturesBase;
        this.objectif = objectif;
        this.fixe = fixe;
        this.image = image;
        this.rotation = 0;
    }

    public String getIdentifiant() { return identifiant; }
    public String getForme()       { return forme; }
    public String getObjectif()    { return objectif; }
    public boolean estFixe()       { return fixe; }
    public String getImage()       { return image; }
    public int getRotation()       { return rotation; }
    
        public boolean tournerHoraire() {
        if (fixe) {
            return false;               // une tuile fixe ne tourne jamais
        }
        rotation = (rotation + 1) % 4;
        return true;
    }

    public boolean estOuverte(int direction) {
        if (direction < 0 || direction > 3) {
            return false;
        }
        int directionReference = (direction - rotation + 4) % 4;
        char lettre = "NESO".charAt(directionReference);
        return ouverturesBase.indexOf(lettre) >= 0;
    }

    public String getOuvertures() {
        String resultat = "";
        for (int d = 0; d < 4; d++) {
            if (estOuverte(d)) {
                resultat += "NESO".charAt(d);   // ordre N, E, S, O
            }
        }
        return resultat;
    }
}

