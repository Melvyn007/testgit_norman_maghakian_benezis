package labyrinthe.modele;

import java.util.ArrayList;
import java.util.Random;

public class Verification {

    public static void main(String[] args) {
        verifierCatalogue();
        verifierTableRotation();
        verifierQuatreRotations();
        verifierTuileFixe();
        verifierArbitrage();
    }

    private static void verifierCatalogue() {
        ArrayList<Tuile> mobiles = Catalogue.creerMobiles();
        Tuile depart = Catalogue.creerFixes()[0][0];
        System.out.println("Mobiles : " + mobiles.size() + " (attendu 34)");
        System.out.println(depart.getIdentifiant() + " fixe=" + depart.estFixe()
                + " (attendu fixe_00_depart_bleu, true)");
    }

    // Reproduit le tableau du sujet avec des tuiles construites à la main
    private static void verifierTableRotation() {
        Tuile coude = new Tuile("mobile_coude_05", "L", "ES", "", false, "/x.png");
        Tuile droit = new Tuile("mobile_droit_02", "I", "NS", "", false, "/x.png");
        Tuile fantome = new Tuile("mobile_fantome", "T", "NEO", "fantome", false, "/x.png");
        String[] attenduCoude = {"ES", "SO", "NO", "NE"};
        String[] attenduDroit = {"NS", "EO", "NS", "EO"};
        String[] attenduFantome = {"NEO", "NES", "ESO", "NSO"};
        for (int q = 0; q < 4; q++) {
            System.out.println(q + " quart(s) : "
                    + coude.getOuvertures() + " (" + attenduCoude[q] + ")  "
                    + droit.getOuvertures() + " (" + attenduDroit[q] + ")  "
                    + fantome.getOuvertures() + " (" + attenduFantome[q] + ")");
            coude.tournerHoraire();
            droit.tournerHoraire();
            fantome.tournerHoraire();
        }
    }

    // Après 4 quarts de tour, chaque mobile du catalogue doit être revenu à l'état initial
    private static void verifierQuatreRotations() {
        int erreurs = 0;
        for (Tuile t : Catalogue.creerMobiles()) {
            String avant = t.getOuvertures();
            String id = t.getIdentifiant();
            String objectif = t.getObjectif();
            for (int i = 0; i < 4; i++) {
                t.tournerHoraire();
            }
            if (!avant.equals(t.getOuvertures()) || t.getRotation() != 0
                    || !id.equals(t.getIdentifiant()) || !objectif.equals(t.getObjectif())) {
                erreurs++;
                System.out.println("ERREUR sur " + id);
            }
        }
        System.out.println("Erreurs après 4 rotations : " + erreurs + " (attendu 0)");
    }

    private static void verifierTuileFixe() {
        Tuile depart = Catalogue.creerFixes()[0][0];
        System.out.println("Rotation du départ : " + depart.tournerHoraire()
                + " (attendu false), ouvertures : " + depart.getOuvertures()
                + " (attendu ES)");
    }

    private static Tuile tuile(String id, String base, String objectif) {
        return new Tuile(id, "I", base, objectif, false, "/x.png");
    }

    private static Tuile[][] matriceUniforme(String base) {
        Tuile[][] m = new Tuile[7][7];
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                m[l][c] = tuile("t" + l + c, base, "");
            }
        }
        return m;
    }

    private static Joueur pion(String nom, int l, int c) {
        Joueur j = new Joueur(nom, nom, 0, 0, new ArrayList<String>());
        j.placer(l, c);
        return j;
    }

    private static String pos(Joueur j) {
        return "(" + j.getLigne() + "," + j.getColonne() + ")";
    }
    
    private static void verifierArbitrage() {
    Partie p = new Partie(2, new Random(5));
    boolean a = p.inserer("N", 3);
    boolean b = p.inserer("N", 3);  // refusé : phase DEPLACEMENT
    boolean c = p.tournerLibre();   // refusé aussi
    boolean d = p.passer();         // Bleu reste sur place
    System.out.println("Bleu : " + a + " " + b + " " + c + " " + d
            + " (true false false true), actif : " + p.getJoueurActif().getNom()
            + " (Rouge), interdit : " + p.getCoteInterdit() + p.getRangInterdit()
            + " (S3)");
    boolean e = p.inserer("S", 3);
    boolean f = p.inserer("N", 3);
    System.out.println("Rouge : " + e + " " + f + " (false true)");
}
    
}
