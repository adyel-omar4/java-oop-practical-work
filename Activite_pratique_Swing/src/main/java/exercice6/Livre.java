package exercice6;

public class Livre implements Empruntable {
    private final String titre;
    private boolean emprunte;

    public Livre(String titre) { this.titre = titre; }

    @Override
    public void emprunter() {
        if (emprunte) System.out.println("Le livre \"" + titre + "\" est déjà emprunté.");
        else { emprunte = true; System.out.println("Livre emprunté : " + titre); }
    }

    @Override
    public void retourner() {
        if (!emprunte) System.out.println("Le livre \"" + titre + "\" n'est pas emprunté.");
        else { emprunte = false; System.out.println("Livre retourné : " + titre); }
    }
}
