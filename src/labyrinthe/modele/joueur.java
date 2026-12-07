/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.modele;

/**
 *
 * @author melvyn
 */
import java.util.ArrayList;

public class joueur {
    // Les informations personnelles et de position du pion
    private String nom;
    private String couleur;
    private int ligne;
    private int colonne;
    private int ligneDepart;
    private int colonneDepart;
    
    // La liste des cartes objectifs et l'index de la carte actuelle
    private ArrayList<String> objectifs;
    private int rangObjectif;

    // Constructeur : appelé quand on crée un nouveau joueur
    public Joueur(String nom, String couleur, int ligneDepart,
                  int colonneDepart, ArrayList<String> objectifs) {
        this.nom = nom;
        this.couleur = couleur;
        this.ligneDepart = ligneDepart;
        this.colonneDepart = colonneDepart;
        
        // Au début, le pion est sur sa case de départ
        this.ligne = ligneDepart;
        this.colonne = colonneDepart;
        
        // On fait une copie de la liste pour qu'elle soit indépendante
        this.objectifs = new ArrayList<>(objectifs);
        this.rangObjectif = 0; // On commence à la première carte (index 0)
    }

    // --- Accesseurs (getters) pour lire les attributs privés ---
    public String getNom() { return nom; }
    public String getCouleur() { return couleur; }
    public int getLigne() { return ligne; }
    public int getColonne() { return colonne; }
    public int getLigneDepart() { return ligneDepart; }
    public int getColonneDepart() { return colonneDepart; }

    // Combien de cartes il reste à trouver
    public int getNombreRestant() {
        return objectifs.size() - rangObjectif;
    }

    // Vrai si toutes les cartes ont été trouvées
    public boolean aTermineObjectifs() {
        return rangObjectif >= objectifs.size();
    }

    // Renvoie le nom de l'objectif actuel (ou "" si tout est fini)
    public String getObjectifCourant() {
        if (aTermineObjectifs()) {
            return "";
        }
        return objectifs.get(rangObjectif);
    }

    // Vrai si le pion est revenu sur son coin de départ
    public boolean estAuDepart() {
        return ligne == ligneDepart && colonne == colonneDepart;
    }

    // Déplace le pion sur le plateau (si les coordonnées sont entre 0 et 6)
    public boolean placer(int ligne, int colonne) {
        if (ligne < 0 || ligne > 6 || colonne < 0 || colonne > 6) {
            return false; // Hors du plateau : on refuse
        }
        this.ligne = ligne;
        this.colonne = colonne;
        return true;
    }

    // Vérifie si la tuile passée contient l'objectif recherché
    public boolean verifierObjectif(Tuile tuile) {
        if (tuile == null || aTermineObjectifs()) {
            return false;
        }
        // En Java, on compare toujours deux textes (String) avec .equals()
        if (tuile.getObjectif().equals(getObjectifCourant())) {
            rangObjectif++; // On passe à la carte suivante
            return true;
        }
        return false;
    }
        // Transporte le joueur si sa ligne ou sa colonne est poussée
    public void subirDecalage(String cote, int rang) {
        // On vérifie que le côté et le rang sont valides
        if (cote == null || (rang != 1 && rang != 3 && rang != 5)) {
            return;
        }
        
        if (cote.equals("N") && colonne == rang) {
            // Poussée depuis le Nord : descend d'une case
            ligne = (ligne + 1) % 7;
        } else if (cote.equals("S") && colonne == rang) {
            // Poussée depuis le Sud : monte d'une case (+6 équivaut à -1 modulo 7)
            ligne = (ligne + 6) % 7;
        } else if (cote.equals("O") && ligne == rang) {
            // Poussée depuis l'Ouest : va à droite d'une case
            colonne = (colonne + 1) % 7;
        } else if (cote.equals("E") && ligne == rang) {
            // Poussée depuis l'Est : va à gauche d'une case
            colonne = (colonne + 6) % 7;
        }
    }

}

