/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labyrinthe.console;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import labyrinthe.modele.Joueur;
import labyrinthe.modele.Partie;
import labyrinthe.modele.Plateau;
import labyrinthe.modele.Scenario;
import labyrinthe.modele.Tuile;

/**
 *
 * @author basti
 */
public class MainConsole {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        boolean demo = Arrays.asList(args).contains("--demo");
        Partie partie;
        if (demo) {
            partie = Scenario.creerDemonstration();
        } else {
            partie = new Partie(demanderNombreJoueurs(clavier), new Random());
        }
        afficherAide();
        afficherEtat(partie);
        boolean continuer = true;
        while (continuer && clavier.hasNextLine()) {
            System.out.print("> ");
            continuer = traiter(partie, clavier.nextLine());
        }
    }

    private static int demanderNombreJoueurs(Scanner clavier) {
        while (true) {
            System.out.print("Nombre de joueurs (2 à 4) : ");
            Integer n = lireEntier(clavier.nextLine().trim());
            if (n != null && n >= 2 && n <= 4) {
                return n;
            }
            System.out.println("Entrez 2, 3 ou 4.");
        }
    }

    private static Integer lireEntier(String texte) {
        try {
            return Integer.parseInt(texte);
        } catch (NumberFormatException e) {
            return null;                   // texte non numérique
        }
    }

    private static void afficherAide() {
        System.out.println("Commandes : etat | objectif | tourner | inserer N 3 | "
                + "aller 2 0 | rester | aide | quitter");
        System.out.println("Lignes et colonnes de 0 à 6. Côtés : N, E, S, O. Rangs : 1, 3 ou 5.");
    }

    private static void afficherEtat(Partie partie) {
        Plateau p = partie.getPlateau();
        System.out.println();
        System.out.println("Joueur actif : " + partie.getJoueurActif().getNom()
                + " - phase " + partie.getPhase());
        System.out.print("      ");
        for (int c = 0; c < 7; c++) {
            System.out.print(String.format("%-7s", c));
        }
        System.out.println();
        for (int l = 0; l < 7; l++) {
            System.out.print(String.format("%-6s", l));
            for (int c = 0; c < 7; c++) {
                Tuile t = p.getTuile(l, c);
                String cellule = (t.estFixe() ? "F" : "M") + t.getOuvertures();
                System.out.print(String.format("%-7s", cellule));
            }
            System.out.println();
        }
        System.out.println("Objectifs sur le plateau :");
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                String objectif = p.getTuile(l, c).getObjectif();
                if (!objectif.equals("")) {
                    System.out.println("  " + objectif + " en (" + l + "," + c + ")");
                }
            }
        }
        System.out.println("Pions :");
        for (int i = 0; i < partie.getNombreJoueurs(); i++) {
            Joueur j = partie.getJoueur(i);
            System.out.println("  " + j.getNom() + " en (" + j.getLigne() + ","
                    + j.getColonne() + "), objectifs restants : " + j.getNombreRestant());
        }
        Tuile libre = p.getLibre();
        System.out.println("Tuile libre : " + libre.getIdentifiant() + ", ouvertures "
                + libre.getOuvertures()
                + (libre.getObjectif().equals("") ? "" : ", objectif " + libre.getObjectif()));
        if (!partie.getCoteInterdit().equals("")) {
            System.out.println("Entrée interdite : " + partie.getCoteInterdit()
                    + partie.getRangInterdit());
        }
    }

    private static void afficherObjectif(Partie partie) {
        Joueur actif = partie.getJoueurActif();
        if (actif.aTermineObjectifs()) {
            System.out.println("Retour au départ en (" + actif.getLigneDepart() + ","
                    + actif.getColonneDepart() + ")");
        } else {
            System.out.println("Votre objectif : " + actif.getObjectifCourant());
        }
    }

    private static void afficherAccessibles(Partie partie) {
        Joueur actif = partie.getJoueurActif();
        boolean[][] acc = partie.getPlateau().casesAccessibles(actif.getLigne(), actif.getColonne());
        System.out.print("Cases accessibles :");
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                if (acc[l][c]) {
                    System.out.print(" (" + l + "," + c + ")");
                }
            }
        }
        System.out.println();
    }

    private static boolean traiter(Partie partie, String ligneLue) {
        String[] mots = ligneLue.trim().split("\\s+");
        String commande = mots[0];

        if (commande.equals("quitter")) {
            System.out.println("Au revoir.");
            return false;
        } else if (commande.equals("etat")) {
            afficherEtat(partie);
        } else if (commande.equals("objectif")) {
            afficherObjectif(partie);
        } else if (commande.equals("aide")) {
            afficherAide();
        } else if (commande.equals("tourner")) {
            partie.tournerLibre();
            System.out.println(partie.getDernierMessage());
            afficherEtat(partie);
        } else if (commande.equals("inserer") && mots.length == 3) {
            Integer rang = lireEntier(mots[2]);
            if (rang == null) {
                afficherAide();
            } else {
                boolean ok = partie.inserer(mots[1].toUpperCase(), rang);
                System.out.println(partie.getDernierMessage());
                if (ok) {
                    afficherEtat(partie);
                    afficherAccessibles(partie);
                }
            }
        } else if (commande.equals("aller") && mots.length == 3) {
            Integer l = lireEntier(mots[1]);
            Integer c = lireEntier(mots[2]);
            if (l == null || c == null) {
                afficherAide();
            } else {
                terminerCommande(partie, partie.deplacer(l, c));
            }
        } else if (commande.equals("rester")) {
            terminerCommande(partie, partie.passer());
        } else {
            afficherAide();                // saisie incorrecte : jamais de plantage
        }
        return true;
    }

    private static void terminerCommande(Partie partie, boolean ok) {
        System.out.println(partie.getDernierMessage());
        if (ok) {
            afficherEtat(partie);
            if (partie.estTerminee()) {
                System.out.println("Victoire de " + partie.getGagnant().getNom() + " !");
            }
        }
    }

    private static void afficherEtat(Partie partie) {
        Plateau p = partie.getPlateau();
        System.out.println();
        System.out.println("Joueur actif : " + partie.getJoueurActif().getNom()
                + " - phase " + partie.getPhase());
        System.out.print("      ");
        for (int c = 0; c < 7; c++) {
            System.out.print(String.format("%-7s", c));
        }
        System.out.println();
        for (int l = 0; l < 7; l++) {
            System.out.print(String.format("%-6s", l));
            for (int c = 0; c < 7; c++) {
                Tuile t = p.getTuile(l, c);
                String cellule = (t.estFixe() ? "F" : "M") + t.getOuvertures();
                System.out.print(String.format("%-7s", cellule));
            }
            System.out.println();
        }
        System.out.println("Objectifs sur le plateau :");
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                String objectif = p.getTuile(l, c).getObjectif();
                if (!objectif.equals("")) {
                    System.out.println("  " + objectif + " en (" + l + "," + c + ")");
                }
            }
        }
        System.out.println("Pions :");
        for (int i = 0; i < partie.getNombreJoueurs(); i++) {
            Joueur j = partie.getJoueur(i);
            System.out.println("  " + j.getNom() + " en (" + j.getLigne() + ","
                    + j.getColonne() + "), objectifs restants : " + j.getNombreRestant());
        }
        Tuile libre = p.getLibre();
        System.out.println("Tuile libre : " + libre.getIdentifiant() + ", ouvertures "
                + libre.getOuvertures()
                + (libre.getObjectif().equals("") ? "" : ", objectif " + libre.getObjectif()));
        if (!partie.getCoteInterdit().equals("")) {
            System.out.println("Entrée interdite : " + partie.getCoteInterdit()
                    + partie.getRangInterdit());
        }
    }

    private static void afficherObjectif(Partie partie) {
        Joueur actif = partie.getJoueurActif();
        if (actif.aTermineObjectifs()) {
            System.out.println("Retour au départ en (" + actif.getLigneDepart() + ","
                    + actif.getColonneDepart() + ")");
        } else {
            System.out.println("Votre objectif : " + actif.getObjectifCourant());
        }
    }

    private static void afficherAccessibles(Partie partie) {
        Joueur actif = partie.getJoueurActif();
        boolean[][] acc = partie.getPlateau().casesAccessibles(actif.getLigne(), actif.getColonne());
        System.out.print("Cases accessibles :");
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                if (acc[l][c]) {
                    System.out.print(" (" + l + "," + c + ")");
                }
            }
        }
        System.out.println();
    }
}
