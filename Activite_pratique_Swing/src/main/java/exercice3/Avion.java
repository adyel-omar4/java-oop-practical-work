package exercice3;

public class Avion extends Vehicule {
    private final String compagnie;
    private final int vitesseMax;

    public Avion(String nom, double prix, String compagnie, int vitesseMax) {
        super(nom, prix);
        this.compagnie = compagnie;
        this.vitesseMax = vitesseMax;
    }

    @Override
    public void emettreSon() { System.out.println("L'avion fait entendre le bruit de ses réacteurs."); }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Compagnie : " + compagnie + "\nVitesse maximale : " + vitesseMax + " km/h");
    }
}
