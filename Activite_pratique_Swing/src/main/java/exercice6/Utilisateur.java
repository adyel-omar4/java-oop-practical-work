package exercice6;

public class Utilisateur {
    private final String nom;

    public Utilisateur(String nom) { this.nom = nom; }

    public void emprunterObjet(Empruntable objet) {
        System.out.println(nom + " souhaite emprunter :");
        objet.emprunter();
    }

    public void retournerObjet(Empruntable objet) {
        System.out.println(nom + " souhaite retourner :");
        objet.retourner();
    }
}
