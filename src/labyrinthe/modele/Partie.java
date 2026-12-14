/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Partie {

    private Plateau plateau;
    private ArrayList<joueur> joueurs;
    private int numeroActif;
    private String phase; // INSERTION, DEPLACEMENT, TERMINEE
    private String coteInterdit; // "" au debut
    private int rangInterdit; // -1 au debut
    private int numeroGagnant; // -1 tant que la partie continue
    private String dernierMessage;

    public Partie(int nombreJoueurs, Random hasard) {
        plateau = new Plateau(hasard);
        ArrayList<String> objectifs = Catalogue.creerObjectifs();
        Collections.shuffle(objectifs, hasard);
        String[] noms = {"Bleu", "Rouge", "Vert", "Jaune"};
        String[] couleurs = {"bleu", "rouge", "vert", "jaune"};
        int[] lignes = {0, 6, 0, 6};
        int[] colonnes = {0, 6, 6, 0};
        ArrayList<ArrayList<String>> listes = new ArrayList<>();
        for (int i = 0; i < nombreJoueurs; i++) {
            listes.add(new ArrayList<String>());
        }
        for (int i = 0; i < objectifs.size(); i++) {
            listes.get(i % nombreJoueurs).add(objectifs.get(i)); // un à un
        }
        joueurs = new ArrayList<>();
        for (int i = 0; i < nombreJoueurs; i++) {
            joueurs.add(new joueur(noms[i], couleurs[i], lignes[i], colonnes[i],
                    listes.get(i)));
        }
        initialiser();
    }

    public Partie(Plateau plateau, ArrayList<joueur> joueurs) {
        this.plateau = plateau;
        this.joueurs = new ArrayList<>(joueurs); // copie la liste, pas les pions
        initialiser();
    }

    private void initialiser() {
        numeroActif = 0;
        phase = "INSERTION";
        coteInterdit = "";
        rangInterdit = -1;
        numeroGagnant = -1;
        dernierMessage = "La partie commence : " + joueurs.get(0).getNom() + " doit insérer une tuile.";
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public int getNombreJoueurs() {
        return joueurs.size();
    }

    public joueur getJoueurActif() {
        return joueurs.get(numeroActif);
    }

    public String getPhase() {
        return phase;
    }

    public String getCoteInterdit() {
        return coteInterdit;
    }

    public int getRangInterdit() {
        return rangInterdit;
    }

    public String getDernierMessage() {
        return dernierMessage;
    }

    public boolean estTerminee() {
        return phase.equals("TERMINEE");
    }

    public joueur getJoueur(int numero) {
        if (numero < 0 || numero >= joueurs.size()) {
            return null;
        }
        return joueurs.get(numero);
    }

    public joueur getGagnant() {
        if (numeroGagnant == -1) {
            return null;
        }
        return joueurs.get(numeroGagnant);
    }

    private String oppose(String cote) {
        if (cote.equals("N")) {
            return "S";
        }
        if (cote.equals("S")) {
            return "N";
        }
        if (cote.equals("E")) {
            return "O";
        }
        return "E";
    }

    public boolean peutInserer(String cote, int rang) {
        if (!phase.equals("INSERTION")) {
            return false;
        }
        if (!plateau.estInsertionGeometrique(cote, rang)) {
            return false;
        }
        return !(cote.equals(coteInterdit) && rang == rangInterdit);
    }

    public boolean tournerLibre() {
        if (!phase.equals("INSERTION")) {
            dernierMessage = estTerminee() ? "La partie est terminée."
                    : "On ne tourne la tuile libre qu'avant d'insérer.";
            return false;
        }
        plateau.getLibre().tournerHoraire();
        dernierMessage = "Tuile libre tournée.";
        return true;
    }

    public boolean inserer(String cote, int rang) {
        if (!peutInserer(cote, rang)) {
            if (estTerminee()) {
                dernierMessage = "La partie est terminée.";
            } else if (phase.equals("DEPLACEMENT")) {
                dernierMessage = "Vous avez déjà inséré : déplacez votre pion.";
            } else if (!plateau.estInsertionGeometrique(cote, rang)) {
                dernierMessage = "Entrée invalide : choisissez N, E, S ou O avec le rang 1, 3 ou 5.";
            } else {
                dernierMessage = "Retour immédiat interdit depuis " + cote + rang + ".";
            }
            return false; // rien d'autre ne change
        }
        plateau.decaler(cote, rang);
        for (joueur j : joueurs) {
            j.subirDecalage(cote, rang);
        }
        coteInterdit = oppose(cote);
        rangInterdit = rang;
        phase = "DEPLACEMENT";
        dernierMessage = getJoueurActif().getNom() + " a inséré depuis "
                + cote + rang + ". Choisissez une destination.";
        return true;
    }

    public boolean deplacer(int ligne, int colonne) {
        if (!phase.equals("DEPLACEMENT")) {
            dernierMessage = estTerminee() ? "La partie est terminée."
                    : "Il faut d'abord insérer une tuile.";
            return false;
        }
        if (!plateau.estDansPlateau(ligne, colonne)) {
            dernierMessage = "Cette case n'existe pas.";
            return false;
        }
        joueur actif = getJoueurActif();
        boolean[][] accessible = plateau.casesAccessibles(actif.getLigne(), actif.getColonne());
        if (!accessible[ligne][colonne]) {
            dernierMessage = "Case inaccessible : un mur bloque le chemin.";
            return false;
        }

        String objectifAvant = actif.getObjectifCourant();
        actif.placer(ligne, colonne);
        boolean trouve = actif.verifierObjectif(plateau.getTuile(ligne, colonne));
        String message = actif.getNom() + " est en (" + ligne + "," + colonne + ").";
        if (trouve) {
            message += " Objectif trouvé : " + objectifAvant + ".";
        }

        if (actif.aTermineObjectifs() && actif.estAuDepart()) {
            numeroGagnant = numeroActif;
            phase = "TERMINEE";
            dernierMessage = message + " " + actif.getNom() + " gagne la partie !";
        } else {
            numeroActif = (numeroActif + 1) % joueurs.size();
            phase = "INSERTION";
            dernierMessage = message + " Au tour de " + getJoueurActif().getNom() + ".";
        }
        return true;
    }

    public boolean passer() {
        joueur actif = getJoueurActif();
        return deplacer(actif.getLigne(), actif.getColonne());
    }
}
