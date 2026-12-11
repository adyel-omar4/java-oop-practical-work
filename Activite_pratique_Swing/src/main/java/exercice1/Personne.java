package exercice1;

public class Personne {
    private final String nom, prenom, email, tel;
    private final int age;

    public Personne(String nom, String prenom, String email, String tel, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.tel = tel;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Nom : " + nom + "\nPrénom : " + prenom + "\nEmail : " + email
                + "\nTéléphone : " + tel + "\nÂge : " + age;
    }
}
