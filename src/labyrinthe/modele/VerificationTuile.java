package labyrinthe.modele;

public class VerificationTuile {

    public static void main(String[] args) {
        Tuile t = new Tuile("test", "L", "ES", "", false, "/labyrinthe/ressources/mobiles/x.png");
        for (int i = 0; i < 4; i++) {
            t.tournerHoraire();
            System.out.println(t.getRotation());
        }
    }
}