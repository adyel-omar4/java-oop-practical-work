package exercice3;

public class Vehicule {
    protected String nom;
    protected double prix;

    public Vehicule(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public void emettreSon() {
        System.out.println("Le véhicule émet un son.");
    }

    public void afficherInformations() {
        System.out.println("Nom : " + nom + "\nPrix : " + prix + " DH");
    }
}
