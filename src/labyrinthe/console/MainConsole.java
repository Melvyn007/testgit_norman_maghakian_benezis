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
    
}
