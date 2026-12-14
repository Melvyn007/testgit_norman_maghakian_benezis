package labyrinthe.ihm;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import labyrinthe.modele.Catalogue;
import labyrinthe.modele.Joueur;
import labyrinthe.modele.Partie;
import labyrinthe.modele.Tuile;

/** Affichage uniquement : cette classe ne modifie jamais le modele. */
public final class Images {
    private final Map<String, BufferedImage> cache = new HashMap<>();

    private BufferedImage charger(String chemin) {
        if (!cache.containsKey(chemin)) {
            try (InputStream flux = Images.class.getResourceAsStream(chemin)) {
                if (flux == null) throw new IllegalStateException("Image absente : " + chemin);
                BufferedImage image = ImageIO.read(flux);
                if (image == null) throw new IllegalStateException("Image illisible : " + chemin);
                cache.put(chemin, image);
            } catch (IOException e) {
                throw new IllegalStateException("Lecture impossible : " + chemin, e);
            }
        }
        return cache.get(chemin);
    }

    private BufferedImage dessinerTuile(Tuile tuile) {
        BufferedImage image = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.translate(32, 32);
        g.rotate(tuile.getRotation() * Math.PI / 2.0);
        g.drawImage(charger(tuile.getImage()), -32, -32, 64, 64, null);
        g.dispose();
        return image;
    }

    public ImageIcon tuile(Tuile tuile) {
        return new ImageIcon(dessinerTuile(tuile));
    }

    public ImageIcon carte(String objectif) {
        String chemin = Catalogue.cheminCarte(objectif);
        return chemin == null ? null : new ImageIcon(charger(chemin));
    }

    private Color couleur(String nom) {
        switch (nom) {
            case "bleu": return new Color(45, 116, 213);
            case "rouge": return new Color(213, 66, 48);
            case "vert": return new Color(51, 161, 81);
            case "jaune": return new Color(241, 198, 34);
            default: return Color.GRAY;
        }
    }

    public ImageIcon casePlateau(Partie partie, int ligne, int colonne,
                                boolean accessible, boolean selectionnee) {
        Tuile t = partie.getPlateau().getTuile(ligne, colonne);
        BufferedImage image = dessinerTuile(t);
        Graphics2D g = image.createGraphics();
        if (accessible) {
            g.setColor(new Color(35, 170, 85, 40));
            g.fillRect(0, 0, 64, 64);
            g.setColor(new Color(20, 133, 65));
            g.drawRect(1, 1, 61, 61);
        }
        if (t.estFixe()) {
            g.setColor(new Color(20, 20, 20, 180));
            g.fillRect(27, 51, 11, 12);
            g.setColor(Color.WHITE);
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 10));
            g.drawString("F", 29, 61);
        }
        int[] x = {14, 49, 49, 14};
        int[] y = {14, 49, 14, 49};
        for (int i = 0; i < partie.getNombreJoueurs(); i++) {
            Joueur j = partie.getJoueur(i);
            if (j.getLigne() == ligne && j.getColonne() == colonne) {
                g.setColor(couleur(j.getCouleur()));
                g.fillOval(x[i] - 9, y[i] - 9, 18, 18);
                g.setColor(Color.BLACK);
                g.drawOval(x[i] - 9, y[i] - 9, 18, 18);
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
                g.drawString(j.getCouleur().substring(0, 1).toUpperCase(), x[i] - 4, y[i] + 4);
            }
        }
        if (selectionnee) {
            g.setColor(new Color(235, 147, 0));
            g.setStroke(new BasicStroke(3));
            g.drawRect(2, 2, 59, 59);
        }
        g.dispose();
        return new ImageIcon(image);
    }
}
