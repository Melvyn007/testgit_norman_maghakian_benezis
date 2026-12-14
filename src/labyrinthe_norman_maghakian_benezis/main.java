/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labyrinthe_norman_maghakian_benezis;

/**
 *
 * @author melvy
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code applicapublic class Main {
System.out.println("A :melvyn norman");
System.out.println("B :Mathieu Maghakian");
System.out.println("C :benezis");
}
    private static void verifierJoueur() {
ArrayList<String> obj = new ArrayList<>();
obj.add("epee");
obj.add("livre");
Joueur bleu = new Joueur("Bleu", "bleu", 0, 0, obj);
int r0 = 0, r1 = 0, r2 = 0, r3 = 0;
bleu.verifierObjectif(tuile("vide", "NS", ""));
r0 = bleu.getNombreRestant();
bleu.verifierObjectif(tuile("e", "NS", "epee"));
r1 = bleu.getNombreRestant();
bleu.verifierObjectif(tuile("e", "NS", "epee"));
r2 = bleu.getNombreRestant();
bleu.verifierObjectif(tuile("l", "NS", "livre"));
r3 = bleu.getNombreRestant();
System.out.println("Restants : " + r0 + " " + r1 + " " + r2 + " " + r3
        +	" (2 1 1 0), courant : [" + bleu.getObjectifCourant() + "] ([])");
}
private static void verifierTransport() {
Joueur bleu = pion("Bleu", 1, 6);
Joueur rouge = pion("Rouge", 1, 2);
Joueur vert = pion("Vert", 2, 2);
for (Joueur j : new Joueur[]{bleu, rouge, vert}) {
j.subirDecalage("O", 1);
}
System.out.println("O1 : " + pos(bleu) + pos(rouge) + pos(vert)
        +	" ((1,0)(1,3)(2,2))");
Joueur a = pion("A", 0, 3);
Joueur b = pion("B", 0, 3);
a.subirDecalage("S", 3);
b.subirDecalage("S", 3);
System.out.println("S3 : " + pos(a) + pos(b) + " ((6,3)(6,3))");
Joueur z = pion("Z", 1, 2);
z.subirDecalage("N", 2);
z.subirDecalage("X", 1);
System.out.println("Invalides : " + pos(z) + " ((1,2))");
}   
}
