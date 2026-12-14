package labyrinthe.modele;

import java.util.ArrayList;

/** Partie courte de verification : 2 joueurs, un objectif chacun. */
public final class Scenario {
    private Scenario() {}

    public static Partie creerDemonstration() {
        Tuile[][] cases = Catalogue.creerFixes();
        ArrayList<Tuile> mobiles = Catalogue.creerMobiles();
        // Reserve un passage vertical sur la colonne de gauche.
        for (int i = 0; i < mobiles.size(); i++) {
            if (mobiles.get(i).getIdentifiant().equals("mobile_droit_01")) {
                cases[1][0] = mobiles.remove(i);
                break;
            }
        }
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                if (cases[l][c] == null) cases[l][c] = mobiles.remove(0);
            }
        }
        Plateau plateau = new Plateau(cases, mobiles.remove(0));
        ArrayList<String> objectifsBleu = new ArrayList<>();
        objectifsBleu.add("epee");
        ArrayList<String> objectifsRouge = new ArrayList<>();
        objectifsRouge.add("livre");
        ArrayList<joueur> joueurs = new ArrayList<>();
        joueurs.add(new joueur("Bleu", "bleu", 0, 0, objectifsBleu));
        joueurs.add(new joueur("Rouge", "rouge", 6, 6, objectifsRouge));
        return new Partie(plateau, joueurs);
    }
}
