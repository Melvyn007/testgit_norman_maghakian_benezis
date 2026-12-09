package labyrinthe.modele;

import java.util.ArrayList;

/** Donnees des images fournies. Chaque appel cree de nouveaux objets. */
public final class Catalogue {
    private Catalogue() {}

    public static Tuile[][] creerFixes() {
        Tuile[][] cases = new Tuile[7][7];
        cases[0][0] = new Tuile("fixe_00_depart_bleu", "L", "ES", "", true, "/labyrinthe/ressources/fixes/fixe_00_depart_bleu.png");
        cases[0][2] = new Tuile("fixe_02_casque", "T", "ESO", "casque", true, "/labyrinthe/ressources/fixes/fixe_02_casque.png");
        cases[0][4] = new Tuile("fixe_04_chandelier", "T", "ESO", "chandelier", true, "/labyrinthe/ressources/fixes/fixe_04_chandelier.png");
        cases[0][6] = new Tuile("fixe_06_depart_vert", "L", "SO", "", true, "/labyrinthe/ressources/fixes/fixe_06_depart_vert.png");
        cases[2][0] = new Tuile("fixe_20_epee", "T", "NES", "epee", true, "/labyrinthe/ressources/fixes/fixe_20_epee.png");
        cases[2][2] = new Tuile("fixe_22_emeraude", "T", "NES", "emeraude", true, "/labyrinthe/ressources/fixes/fixe_22_emeraude.png");
        cases[2][4] = new Tuile("fixe_24_coffre", "T", "ESO", "coffre", true, "/labyrinthe/ressources/fixes/fixe_24_coffre.png");
        cases[2][6] = new Tuile("fixe_26_anneau", "T", "NSO", "anneau", true, "/labyrinthe/ressources/fixes/fixe_26_anneau.png");
        cases[4][0] = new Tuile("fixe_40_crane", "T", "NES", "crane", true, "/labyrinthe/ressources/fixes/fixe_40_crane.png");
        cases[4][2] = new Tuile("fixe_42_cles", "T", "NEO", "cles", true, "/labyrinthe/ressources/fixes/fixe_42_cles.png");
        cases[4][4] = new Tuile("fixe_44_couronne", "T", "NSO", "couronne", true, "/labyrinthe/ressources/fixes/fixe_44_couronne.png");
        cases[4][6] = new Tuile("fixe_46_carte", "T", "NSO", "carte", true, "/labyrinthe/ressources/fixes/fixe_46_carte.png");
        cases[6][0] = new Tuile("fixe_60_depart_jaune", "L", "NE", "", true, "/labyrinthe/ressources/fixes/fixe_60_depart_jaune.png");
        cases[6][2] = new Tuile("fixe_62_bourse", "T", "NEO", "bourse", true, "/labyrinthe/ressources/fixes/fixe_62_bourse.png");
        cases[6][4] = new Tuile("fixe_64_livre", "T", "NEO", "livre", true, "/labyrinthe/ressources/fixes/fixe_64_livre.png");
        cases[6][6] = new Tuile("fixe_66_depart_rouge", "L", "NO", "", true, "/labyrinthe/ressources/fixes/fixe_66_depart_rouge.png");
        return cases;
    }

    public static ArrayList<Tuile> creerMobiles() {
        ArrayList<Tuile> resultat = new ArrayList<>();
        resultat.add(new Tuile("mobile_coude_01", "L", "NO", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_01.png"));
        resultat.add(new Tuile("mobile_coude_02", "L", "SO", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_02.png"));
        resultat.add(new Tuile("mobile_droit_01", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_01.png"));
        resultat.add(new Tuile("mobile_troll", "T", "NEO", "troll", false, "/labyrinthe/ressources/mobiles/mobile_troll.png"));
        resultat.add(new Tuile("mobile_coude_03", "L", "SO", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_03.png"));
        resultat.add(new Tuile("mobile_droit_02", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_02.png"));
        resultat.add(new Tuile("mobile_droit_03", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_03.png"));
        resultat.add(new Tuile("mobile_rat", "T", "NEO", "rat", false, "/labyrinthe/ressources/mobiles/mobile_rat.png"));
        resultat.add(new Tuile("mobile_coude_04", "L", "SO", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_04.png"));
        resultat.add(new Tuile("mobile_coude_05", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_05.png"));
        resultat.add(new Tuile("mobile_droit_04", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_04.png"));
        resultat.add(new Tuile("mobile_fantome", "T", "NEO", "fantome", false, "/labyrinthe/ressources/mobiles/mobile_fantome.png"));
        resultat.add(new Tuile("mobile_coude_06", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_06.png"));
        resultat.add(new Tuile("mobile_droit_05", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_05.png"));
        resultat.add(new Tuile("mobile_droit_06", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_06.png"));
        resultat.add(new Tuile("mobile_araignee", "T", "NEO", "araignee", false, "/labyrinthe/ressources/mobiles/mobile_araignee.png"));
        resultat.add(new Tuile("mobile_coude_07", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_07.png"));
        resultat.add(new Tuile("mobile_coude_08", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_08.png"));
        resultat.add(new Tuile("mobile_lezard", "T", "NEO", "lezard", false, "/labyrinthe/ressources/mobiles/mobile_lezard.png"));
        resultat.add(new Tuile("mobile_genie", "T", "NEO", "genie", false, "/labyrinthe/ressources/mobiles/mobile_genie.png"));
        resultat.add(new Tuile("mobile_droit_07", "I", "EO", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_07.png"));
        resultat.add(new Tuile("mobile_droit_08", "I", "EO", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_08.png"));
        resultat.add(new Tuile("mobile_droit_09", "I", "EO", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_09.png"));
        resultat.add(new Tuile("mobile_droit_10", "I", "EO", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_10.png"));
        resultat.add(new Tuile("mobile_coude_09", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_09.png"));
        resultat.add(new Tuile("mobile_coude_10", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/mobile_coude_10.png"));
        resultat.add(new Tuile("mobile_droit_11", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_11.png"));
        resultat.add(new Tuile("mobile_droit_12", "I", "NS", "", false, "/labyrinthe/ressources/mobiles/mobile_droit_12.png"));
        resultat.add(new Tuile("mobile_papillon", "L", "ES", "papillon", false, "/labyrinthe/ressources/mobiles/mobile_papillon.png"));
        resultat.add(new Tuile("mobile_scarabee", "L", "ES", "scarabee", false, "/labyrinthe/ressources/mobiles/mobile_scarabee.png"));
        resultat.add(new Tuile("mobile_chauve_souris", "L", "ES", "chauve_souris", false, "/labyrinthe/ressources/mobiles/mobile_chauve_souris.png"));
        resultat.add(new Tuile("mobile_hibou", "L", "ES", "hibou", false, "/labyrinthe/ressources/mobiles/mobile_hibou.png"));
        resultat.add(new Tuile("mobile_sorciere", "L", "ES", "sorciere", false, "/labyrinthe/ressources/mobiles/mobile_sorciere.png"));
        resultat.add(new Tuile("mobile_dragon", "L", "ES", "dragon", false, "/labyrinthe/ressources/mobiles/mobile_dragon.png"));
        return resultat;
    }

    public static ArrayList<String> creerObjectifs() {
        ArrayList<String> resultat = new ArrayList<>();
        resultat.add("papillon");
        resultat.add("anneau");
        resultat.add("scarabee");
        resultat.add("chauve_souris");
        resultat.add("livre");
        resultat.add("crane");
        resultat.add("epee");
        resultat.add("hibou");
        resultat.add("sorciere");
        resultat.add("troll");
        resultat.add("casque");
        resultat.add("emeraude");
        resultat.add("lezard");
        resultat.add("chandelier");
        resultat.add("rat");
        resultat.add("cles");
        resultat.add("couronne");
        resultat.add("bourse");
        resultat.add("coffre");
        resultat.add("genie");
        resultat.add("fantome");
        resultat.add("carte");
        resultat.add("dragon");
        resultat.add("araignee");
        return resultat;
    }

    public static String libelle(String objectif) {
        if (objectif == null || objectif.isEmpty()) return "Retour au depart";
        switch (objectif) {
            case "papillon": return "Papillon";
            case "anneau": return "Anneau";
            case "scarabee": return "Scarabée";
            case "chauve_souris": return "Chauve-souris";
            case "livre": return "Livre";
            case "crane": return "Crâne";
            case "epee": return "Épée";
            case "hibou": return "Hibou";
            case "sorciere": return "Sorcière";
            case "troll": return "Troll";
            case "casque": return "Casque";
            case "emeraude": return "Émeraude";
            case "lezard": return "Lézard";
            case "chandelier": return "Chandelier";
            case "rat": return "Rat";
            case "cles": return "Clés";
            case "couronne": return "Couronne";
            case "bourse": return "Bourse";
            case "coffre": return "Coffre";
            case "genie": return "Génie";
            case "fantome": return "Fantôme";
            case "carte": return "Carte au trésor";
            case "dragon": return "Dragon";
            case "araignee": return "Araignée";
            default: return objectif;
        }
    }

    public static String cheminCarte(String objectif) {
        if (objectif == null || objectif.isEmpty()) return null;
        return "/labyrinthe/ressources/objectifs/carte_" + objectif + ".png";
    }
}
