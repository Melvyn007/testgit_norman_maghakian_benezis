# Projet Java CPO — Labyrinthe

Implémentation complète du jeu de société **Labyrinthe** en Java (console et interface graphique Swing) reposant sur un moteur métier unique.

## Équipe et environnement
* **Membres du groupe :**
  * NORMAN Melvyn — GitHub : `@Melvyn007`
  * MAGHAKIAN Mathieu — GitHub : `@BastienBenezis`
  * BENEZIS Bastien — GitHub : `@maghakianmathieu-arch`
* **Environnement :** Apache NetBeans, projet Java with Ant, JDK [indiquer votre version, ex: 17 ou 21].

## Lancement du projet

### 1. Interface graphique (Swing)
1. Ouvrir le projet dans NetBeans.
2. Faire un clic droit sur le projet > **Properties > Run**.
3. Définir **Main Class** sur `labyrinthe.ihm.MainGraphique`.
4. *(Optionnel)* Ajouter `--demo` dans **Arguments** pour lancer le scénario de démonstration à 2 joueurs.
5. Exécuter le projet (**Run Project** / `F6`).

### 2. Interface console
1. Dans **Properties > Run**, définir **Main Class** sur `labyrinthe.console.MainConsole`.
2. *(Optionnel)* Ajouter `--demo` dans **Arguments** pour rejouer le scénario court imposé.
3. Exécuter le projet et saisir les commandes (`etat`, `objectif`, `tourner`, `inserer N 3`, `aller 2 0`, `rester`, `aide`, `quitter`).

### 3. Tests unitaires isolés
* Lancer le fichier `src/labyrinthe/modele/Verification.java` (**Run File** / `Maj + F6`).

## Recette et tests réussis
* **J1 (Tuiles & rotations) :** Conservation des identifiants et objectifs après 4 rotations horaires, blocage de rotation sur les 16 tuiles fixes.
* **J2 (Plateau & poussées) :** Construction déterministe avec graine `Random`, maintien de l'invariant des 50 tuiles distinctes et 24 objectifs après décalage sur les 4 côtés (`N`, `E`, `S`, `O`), rejet des entrées géométriquement invalides (`N0`, `E2`, etc.).
* **J3 (Joueurs, transport & chemins) :** Parcours en largeur (BFS) sans boucle infinie sur les cycles fermés, transport simultané des pions sur les rangées poussées avec passage d'un bord à l'autre modulo 7.
* **J4 (Arbitrage) :** Interdiction du retour immédiat (ex: `S3` interdit après `N3`), validation d'un seul objectif en fin de déplacement, retour obligatoire à la case de départ après le dernier objectif.
* **J5 à J7 (Console & Swing) :** Parité stricte d'état entre console et interface graphique sur le scénario `--demo` (victoire de Bleu en 3 tours), masquage automatique des objectifs entre deux tours, gestion des parties à 2, 3 et 4 joueurs.

## Bilan du projet
* **Répartition du travail :**
  * *[Membre 1]* : Modélisation des tuiles (`Tuile`), rotations, intégration du catalogue et tests unitaires (`Verification`).
  * *[Membre 2]* : Construction du plateau (`Plateau`), mécanisme de décalage, recherche de chemins accessibles (`casesAccessibles`), gestion des joueurs (`Joueur`) et transport.
  * *[Membre 3]* : Arbitrage des règles (`Partie`), interface console (`MainConsole`) et interface graphique Swing (`FenetreLabyrinthe`, `MainGraphique`).
* **Choix de conception :**
  * Séparation stricte entre le modèle (`labyrinthe.modele`) et les vues (`labyrinthe.console` et `labyrinthe.ihm`) : aucune règle métier n'est codée dans les boutons ou la console, et toute action illégale renvoie `false` en conservant l'état intact.
  * Chargement exclusif des 74 images via des chemins de ressources relatifs (`/labyrinthe/ressources/...`) et `getResourceAsStream` pour garantir la portabilité sur n'importe quel poste.
* **Difficultés rencontrées et limites :**
  * Synchronisation des fichiers `.form` de NetBeans sous Git (résolue en évitant les modifications simultanées sur le formulaire).
  * Limites : conformes au cahier des charges (aucune IA ni sauvegarde de partie implémentée).
