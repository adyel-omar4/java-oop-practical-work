package exercice5;

public abstract class Figure {
    protected String nom;

    protected Figure(String nom) { this.nom = nom; }

    public abstract double calculerAire();
    public abstract double calculerPerimetre();

    public void afficherDetails() {
        System.out.printf("%s — Aire : %.2f — Périmètre : %.2f%n",
                nom, calculerAire(), calculerPerimetre());
    }
}
