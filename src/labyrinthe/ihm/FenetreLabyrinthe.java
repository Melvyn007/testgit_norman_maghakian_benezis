/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package labyrinthe.ihm;

import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import labyrinthe.modele.Partie;
import labyrinthe.modele.Scenario;
import labyrinthe.modele.Tuile;
import labyrinthe.modele.joueur;

public class FenetreLabyrinthe extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreLabyrinthe.class.getName());

    /**
     * Creates new form FenetreLabyrinthe
     */
    private Partie partie;
    private final Images images = new Images();
    private final JButton[][] boutonsCases = new JButton[7][7];
    private final JButton[][] boutonsInsertion = new JButton[4][3];
    private int ligneSelectionnee = -1;
    private int colonneSelectionnee = -1;
    private boolean objectifVisible = false;
    private boolean demonstration;

    public FenetreLabyrinthe(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        choixJoueurs.setSelectedItem("3");
        installerPlateau();
        nouvellePartie();
        pack();
    }



    private JButton creerBouton() {
        JButton b = new JButton();
        b.setMargin(new java.awt.Insets(0, 0, 0, 0));
        b.setPreferredSize(new java.awt.Dimension(64, 64));
        b.setFocusPainted(false);
        return b;
    }

    private int numeroCote(String cote) {
        return "NESO".indexOf(cote);       // N0, E1, S2, O3
    }

    private void installerPlateau() {
        zonePlateau.setLayout(new java.awt.GridLayout(9, 9, 0, 0));
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (r >= 1 && r <= 7 && c >= 1 && c <= 7) {
                    final int ligne = r - 1;
                    final int colonne = c - 1;
                    JButton bouton = creerBouton();
                    bouton.setBorder(javax.swing.BorderFactory.createEmptyBorder());
                    bouton.addActionListener(e -> selectionner(ligne, colonne));
                    boutonsCases[ligne][colonne] = bouton;
                    zonePlateau.add(bouton);
                    continue;
                }
                String cote = null;
                int rang = 0;
                if (r == 0 && c % 2 == 0 && c >= 2 && c <= 6) {
                    cote = "N";
                    rang = c - 1;
                } else if (r == 8 && c % 2 == 0 && c >= 2 && c <= 6) {
                    cote = "S";
                    rang = c - 1;
                } else if (c == 0 && r % 2 == 0 && r >= 2 && r <= 6) {
                    cote = "O";
                    rang = r - 1;
                } else if (c == 8 && r % 2 == 0 && r >= 2 && r <= 6) {
                    cote = "E";
                    rang = r - 1;
                }
                if (cote == null) {
                    zonePlateau.add(new JLabel());          // emplacement vide
                } else {
                    final String coteFinal = cote;
                    final int rangFinal = rang;
                    JButton bouton = creerBouton();
                    bouton.setText(cote + rang);
                    bouton.addActionListener(e -> insererDepuis(coteFinal, rangFinal));
                    boutonsInsertion[numeroCote(cote)][(rang - 1) / 2] = bouton;
                    zonePlateau.add(bouton);
                }
            }
        }
    }

    // Provisoire : seront remplacées à J7
   private void effacerSelection() {
     ligneSelectionnee = -1;
     colonneSelectionnee = -1;
 }

 private void selectionner(int ligne, int colonne) {
     if (!partie.getPhase().equals("DEPLACEMENT")) {
         return;
     }
     joueur actif = partie.getJoueurActif();
     boolean[][] acc = partie.getPlateau().casesAccessibles(actif.getLigne(), actif.getColonne());
     if (acc[ligne][colonne]) {
         ligneSelectionnee = ligne;      // on mémorise seulement : le pion ne bouge pas
         colonneSelectionnee = colonne;
     }
     actualiser();
 }

 private void tournerLibre() {
     partie.tournerLibre();
     actualiser();
 }

 private void insererDepuis(String cote, int rang) {
     if (partie.inserer(cote, rang)) {
         effacerSelection();
     }
     actualiser();                       // dans tous les cas, pour afficher le message
 }
     private void validerDestination() {
        if (ligneSelectionnee < 0) {
            lblMessage.setText("Sélectionnez d'abord une destination.");
            return;
        }
        if (partie.deplacer(ligneSelectionnee, colonneSelectionnee)) {
            effacerSelection();
            objectifVisible = false;
        }
        actualiser();
    }

    private void rester() {
        if (partie.passer()) {
            effacerSelection();
            objectifVisible = false;
        }
        actualiser();
    }

    private void changerVisibiliteObjectif() {
        if (partie.estTerminee()) {
            return;
        }
        objectifVisible = !objectifVisible;
        actualiser();
    }
    private void nouvellePartie() {
        if (demonstration) {
            partie = Scenario.creerDemonstration();
        } else {
            int nombre = Integer.parseInt((String) choixJoueurs.getSelectedItem());
            partie = new Partie(nombre, new Random());
        }
        effacerSelection();
        objectifVisible = false;
        actualiser();
    }

    private void actualiser() {
        joueur actif = partie.getJoueurActif();
        String phase = partie.getPhase();
        boolean deplacement = phase.equals("DEPLACEMENT");
        boolean termine = partie.estTerminee();

        // 1. cases : accessibles calculées une seule fois, seulement en DEPLACEMENT
        boolean[][] accessible = new boolean[7][7];
        if (deplacement) {
            accessible = partie.getPlateau().casesAccessibles(actif.getLigne(), actif.getColonne());
        }
        rafraichirCases(accessible);
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                boutonsCases[l][c].setEnabled(deplacement && accessible[l][c]);
            }
        }

        // 2. tuile libre
        rafraichirLibre();

        // 3. les 12 entrées
        String[] cotes = {"N", "E", "S", "O"};
        for (int n = 0; n < 4; n++) {
            for (int k = 0; k < 3; k++) {
                int rang = 2 * k + 1;
                JButton b = boutonsInsertion[n][k];
                b.setEnabled(partie.peutInserer(cotes[n], rang));
                boolean interdite = phase.equals("INSERTION")
                        && partie.getCoteInterdit().equals(cotes[n])
                        && partie.getRangInterdit() == rang;
                b.setToolTipText(interdite ? "Entrée interdite : retour immédiat"
                        : "Insérer depuis " + cotes[n] + rang);
            }
        }

        // 4. textes
        lblTour.setText(termine ? "Victoire de " + partie.getGagnant().getNom()
                : actif.getNom() + " - phase " + phase);
        lblDestination.setText(ligneSelectionnee < 0 ? "Aucune destination"
                : "Destination : (" + ligneSelectionnee + "," + colonneSelectionnee + ")");
        String progression = "<html>";
        for (int i = 0; i < partie.getNombreJoueurs(); i++) {
            joueur j = partie.getJoueur(i);
            progression += j.getNom() + " : " + (j.aTermineObjectifs() ? "retour au départ"
                    : j.getNombreRestant() + " restant(s)") + "<br>";
        }
        lblProgression.setText(progression + "</html>");
        lblMessage.setText("<html>" + partie.getDernierMessage()
                + (demonstration ? "<br>(Démonstration : 2 joueurs, un objectif chacun)" : "")
                + "</html>");

        // 5. carte courante : masquée par défaut, jamais celle des autres
        if (termine) {
            lblObjectif.setIcon(null);
            lblObjectif.setText("Partie terminée");
        } else if (objectifVisible) {
            ImageIcon carte = images.carte(actif.getObjectifCourant());
            if (carte == null) {
                lblObjectif.setIcon(null);
                lblObjectif.setText("Retour au départ (" + actif.getLigneDepart() + ","
                        + actif.getColonneDepart() + ")");
            } else {
                lblObjectif.setIcon(carte);
                lblObjectif.setText(actif.getObjectifCourant());
            }
        } else {
            lblObjectif.setIcon(null);
            lblObjectif.setText("Objectif masqué");
        }

        // 6. boutons de commande, selon le tableau du sujet
        btnTourner.setEnabled(phase.equals("INSERTION"));
        btnValider.setEnabled(deplacement && ligneSelectionnee >= 0);
        btnRester.setEnabled(deplacement);
        btnObjectif.setEnabled(!termine);
        btnObjectif.setText(objectifVisible ? "Masquer mon objectif" : "Afficher mon objectif");
        btnNouvelle.setEnabled(true);
    }


    private void rafraichirCases(boolean[][] accessible) {
        for (int l = 0; l < 7; l++) {
            for (int c = 0; c < 7; c++) {
                boolean choisie = (l == ligneSelectionnee && c == colonneSelectionnee);
                ImageIcon icone = images.casePlateau(partie, l, c, accessible[l][c], choisie);
                boutonsCases[l][c].setIcon(icone);
                boutonsCases[l][c].setDisabledIcon(icone);
                boutonsCases[l][c].setText("");
                Tuile t = partie.getPlateau().getTuile(l, c);
                boutonsCases[l][c].setToolTipText("(" + l + "," + c + ") ouvertures "
                        + t.getOuvertures()
                        + (t.getObjectif().equals("") ? "" : ", objectif " + t.getObjectif()));
            }
        }
    }

    private void rafraichirLibre() {
        Tuile libre = partie.getPlateau().getLibre();
        lblLibre.setIcon(images.tuile(libre));
        lblLibre.setText("Libre : " + libre.getOuvertures()
                + (libre.getObjectif().equals("") ? "" : " (" + libre.getObjectif() + ")"));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonePlateau = new javax.swing.JPanel();
        zoneCommande = new javax.swing.JPanel();
        lblTour = new javax.swing.JLabel();
        lblLibre = new javax.swing.JLabel();
        btnTourner = new javax.swing.JButton();
        lblObjectif = new javax.swing.JLabel();
        btnObjectif = new javax.swing.JButton();
        lblDestination = new javax.swing.JLabel();
        btnValider = new javax.swing.JButton();
        btnRester = new javax.swing.JButton();
        lblProgression = new javax.swing.JLabel();
        lblMessage = new javax.swing.JLabel();
        choixJoueurs = new javax.swing.JComboBox<>();
        btnNouvelle = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Labyrinthe");

        zonePlateau.setPreferredSize(new java.awt.Dimension(576, 576));

        javax.swing.GroupLayout zonePlateauLayout = new javax.swing.GroupLayout(zonePlateau);
        zonePlateau.setLayout(zonePlateauLayout);
        zonePlateauLayout.setHorizontalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 576, Short.MAX_VALUE)
        );
        zonePlateauLayout.setVerticalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 558, Short.MAX_VALUE)
        );

        getContentPane().add(zonePlateau, java.awt.BorderLayout.LINE_START);

        zoneCommande.setLayout(new java.awt.GridLayout(12, 1));

        lblTour.setText("lblTour");
        zoneCommande.add(lblTour);

        lblLibre.setText("lblLibre");
        lblLibre.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblLibre.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        zoneCommande.add(lblLibre);

        btnTourner.setText("Tourner la tuile libre");
        btnTourner.addActionListener(this::btnTournerActionPerformed);
        zoneCommande.add(btnTourner);

        lblObjectif.setText("Objectif masqué");
        lblObjectif.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblObjectif.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        zoneCommande.add(lblObjectif);

        btnObjectif.setText("Afficher mon Objectif");
        btnObjectif.addActionListener(this::btnObjectifActionPerformed);
        zoneCommande.add(btnObjectif);

        lblDestination.setText("Aucune Destination");
        zoneCommande.add(lblDestination);

        btnValider.setText("Valider le déplacement");
        btnValider.addActionListener(this::btnValiderActionPerformed);
        zoneCommande.add(btnValider);

        btnRester.setText("Rester sur place");
        btnRester.addActionListener(this::btnResterActionPerformed);
        zoneCommande.add(btnRester);

        lblProgression.setText("lblProgression");
        zoneCommande.add(lblProgression);

        lblMessage.setText("lblMessage");
        zoneCommande.add(lblMessage);

        choixJoueurs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2", "3", "4" }));
        choixJoueurs.addActionListener(this::choixJoueursActionPerformed);
        zoneCommande.add(choixJoueurs);

        btnNouvelle.setText("Nouvelle partie");
        btnNouvelle.addActionListener(this::btnNouvelleActionPerformed);
        zoneCommande.add(btnNouvelle);

        getContentPane().add(zoneCommande, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTournerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTournerActionPerformed
        partie.getPlateau().getLibre().tournerHoraire();   // provisoire, remplacé à J7
        rafraichirLibre();
    }//GEN-LAST:event_btnTournerActionPerformed

    private void choixJoueursActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choixJoueursActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_choixJoueursActionPerformed

    private void btnValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderActionPerformed
            validerDestination();        // TODO add your handling code here:
    }//GEN-LAST:event_btnValiderActionPerformed

    private void btnObjectifActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObjectifActionPerformed
            changerVisibiliteObjectif();  // TODO add your handling code here:
    }//GEN-LAST:event_btnObjectifActionPerformed

    private void btnNouvelleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNouvelleActionPerformed
                    if (!partie.estTerminee()) {
            int choix = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Abandonner la partie en cours ?", "Nouvelle partie",
                    javax.swing.JOptionPane.YES_NO_OPTION);
            if (choix != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }
        nouvellePartie();

        // TODO add your handling code here:
    }//GEN-LAST:event_btnNouvelleActionPerformed

    private void btnResterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResterActionPerformed
            rester();// TODO add your handling code here:
    }//GEN-LAST:event_btnResterActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnNouvelle;
    private javax.swing.JButton btnObjectif;
    private javax.swing.JButton btnRester;
    private javax.swing.JButton btnTourner;
    private javax.swing.JButton btnValider;
    private javax.swing.JComboBox<String> choixJoueurs;
    private javax.swing.JLabel lblDestination;
    private javax.swing.JLabel lblLibre;
    private javax.swing.JLabel lblMessage;
    private javax.swing.JLabel lblObjectif;
    private javax.swing.JLabel lblProgression;
    private javax.swing.JLabel lblTour;
    private javax.swing.JPanel zoneCommande;
    private javax.swing.JPanel zonePlateau;
    // End of variables declaration//GEN-END:variables
}
