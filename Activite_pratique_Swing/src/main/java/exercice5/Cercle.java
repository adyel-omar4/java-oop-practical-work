package exercice5;

public class Cercle extends Figure {
    private final double rayon;

    public Cercle(double rayon) {
        super("Cercle");
        if (rayon <= 0) throw new IllegalArgumentException("Le rayon doit être positif.");
        this.rayon = rayon;
    }

    @Override
    public double calculerAire() { return Math.PI * rayon * rayon; }

    @Override
    public double calculerPerimetre() { return 2 * Math.PI * rayon; }
}
