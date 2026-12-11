package exercice3;

public class Moto extends Vehicule {
    private final String marque;
    private final int puissance;

    public Moto(String nom, double prix, String marque, int puissance) {
        super(nom, prix);
        this.marque = marque;
        this.puissance = puissance;
    }

    @Override
    public void emettreSon() { System.out.println("La moto vrombit : vroum !"); }

    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Marque : " + marque + "\nPuissance : " + puissance + " cm³");
    }
}
