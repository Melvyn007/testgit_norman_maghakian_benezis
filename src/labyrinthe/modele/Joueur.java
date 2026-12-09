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
}


