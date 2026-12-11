package exercice1;

public class Adherent extends Personne {
    private final int numAdherent;

    public Adherent(String nom, String prenom, String email, String tel, int age, int numAdherent) {
        super(nom, prenom, email, tel, age);
        this.numAdherent = numAdherent;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNuméro adhérent : " + numAdherent;
    }
}
