package exercice6;

public class EmpruntApp {
    public static void main(String[] args) {
        Utilisateur utilisateur = new Utilisateur("Omar");
        Empruntable livre = new Livre("Clean Code");
        Empruntable dvd = new DVD("Documentaire Java");
        utilisateur.emprunterObjet(livre);
        utilisateur.emprunterObjet(livre);
        utilisateur.emprunterObjet(dvd);
        utilisateur.retournerObjet(livre);
        utilisateur.emprunterObjet(livre);
    }
}
