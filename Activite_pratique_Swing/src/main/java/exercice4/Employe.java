package exercice4;

public abstract class Employe {
    protected String nom, prenom, email, telephone;
    protected double salaire;

    public Employe() { }

    public Employe(String nom, String prenom, String email, String telephone, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.salaire = salaire;
    }

    public abstract double calculerSalaire();

    public void afficherInformations() {
        System.out.println("Nom : " + nom + " " + prenom + "\nEmail : " + email
                + "\nTéléphone : " + telephone + "\nSalaire calculé : "
                + String.format("%.2f DH", calculerSalaire()));
    }
}
