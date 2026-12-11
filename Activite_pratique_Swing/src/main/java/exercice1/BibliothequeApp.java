package exercice1;

public class BibliothequeApp {
    public static void main(String[] args) {
        Adherent adherent = new Adherent("Dupont", "Jean", "jean@example.com", "0612345678", 25, 1001);
        Auteur auteur = new Auteur("Hugo", "Victor", "victor@example.com", "0611111111", 83, 2001);
        Livre livre = new Livre(123456, "Les Misérables", auteur);
        System.out.println("========== ADHÉRENT ==========\n" + adherent);
        System.out.println("\n========== LIVRE ==========\n" + livre);
    }
}
