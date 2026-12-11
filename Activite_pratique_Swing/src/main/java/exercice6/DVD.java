package exercice6;

public class DVD implements Empruntable {
    private final String titre;
    private boolean emprunte;

    public DVD(String titre) { this.titre = titre; }

    @Override
    public void emprunter() {
        if (emprunte) System.out.println("Le DVD \"" + titre + "\" est déjà emprunté.");
        else { emprunte = true; System.out.println("DVD emprunté : " + titre); }
    }

    @Override
    public void retourner() {
        if (!emprunte) System.out.println("Le DVD \"" + titre + "\" n'est pas emprunté.");
        else { emprunte = false; System.out.println("DVD retourné : " + titre); }
    }
}
