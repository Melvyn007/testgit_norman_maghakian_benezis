/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.modele;

/**
 *
 * @author melvy
 */

import java.util.ArrayList;

public class Joueur {

    private String nom;
    private String couleur;
    private int ligne;
    private int colonne;
    private int ligneDepart;
    private int colonneDepart;
    private ArrayList<String> objectifs;
    private int rangObjectif;

    public Joueur(String nom, String couleur, int ligneDepart,
                  int colonneDepart, ArrayList<String> objectifs) {
        this.nom = nom;
        this.couleur = couleur;
        this.ligneDepart = ligneDepart;
        this.colonneDepart = colonneDepart;
        this.ligne = ligneDepart;          // le pion commence à son départ
        this.colonne = colonneDepart;
        this.objectifs = new ArrayList<>(objectifs);
        this.rangObjectif = 0;
    }

    public String getNom()          { return nom; }
    public String getCouleur()      { return couleur; }
    public int getLigne()           { return ligne; }
    public int getColonne()         { return colonne; }
    public int getLigneDepart()     { return ligneDepart; }
    public int getColonneDepart()   { return colonneDepart; }
    public int getNombreRestant() {
        return objectifs.size() - rangObjectif;
    }

    public boolean aTermineObjectifs() {
        return rangObjectif >= objectifs.size();
    }

    public String getObjectifCourant() {
        if (aTermineObjectifs()) {
            return "";
        }
        return objectifs.get(rangObjectif);
    }

    public boolean estAuDepart() {
        return ligne == ligneDepart && colonne == colonneDepart;
    }

    public boolean placer(int ligne, int colonne) {
        if (ligne < 0 || ligne > 6 || colonne < 0 || colonne > 6) {
            return false;                  // le pion ne bouge pas
        }
        this.ligne = ligne;
        this.colonne = colonne;
        return true;
    }

    public boolean verifierObjectif(Tuile tuile) {
        if (tuile == null || aTermineObjectifs()) {
            return false;
        }
        if (!objectifs.get(rangObjectif).equals(tuile.getObjectif())) {
            return false;                  // equals, jamais == pour des String
        }
        rangObjectif++;
        return true;
    }
    public void subirDecalage(String cote, int rang) {
        if (cote == null || (rang != 1 && rang != 3 && rang != 5)) {
            return;                        // côté ou rang invalide : rien
        }
        if (cote.equals("N") && colonne == rang) {
            ligne = (ligne + 1) % 7;
        } else if (cote.equals("S") && colonne == rang) {
            ligne = (ligne + 6) % 7;
        } else if (cote.equals("O") && ligne == rang) {
            colonne = (colonne + 1) % 7;
        } else if (cote.equals("E") && ligne == rang) {
            colonne = (colonne + 6) % 7;
        }
    }
        public ArrayList<String> getObjectifs() {
        return new ArrayList<>(objectifs);   // copie : on n'expose pas la liste interne
    }

}



