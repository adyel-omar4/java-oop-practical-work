package exercice1;

public class Livre {
    private final int isbn;
    private final String titre;
    private final Auteur auteur;

    public Livre(int isbn, String titre, Auteur auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
    }

    @Override
    public String toString() {
        return "ISBN : " + isbn + "\nTitre : " + titre + "\nAuteur :\n" + auteur;
    }
}
