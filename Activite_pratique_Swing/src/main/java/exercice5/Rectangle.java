package exercice5;

public class Rectangle extends Figure {
    private final double longueur, largeur;

    public Rectangle(double longueur, double largeur) {
        super("Rectangle");
        if (longueur <= 0 || largeur <= 0)
            throw new IllegalArgumentException("Les dimensions doivent être positives.");
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public double calculerAire() { return longueur * largeur; }

    @Override
    public double calculerPerimetre() { return 2 * (longueur + largeur); }
}
