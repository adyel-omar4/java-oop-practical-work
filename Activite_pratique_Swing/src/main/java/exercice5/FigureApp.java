package exercice5;

public class FigureApp {
    public static void main(String[] args) {
        Figure[] figures = { new Cercle(5), new Rectangle(10, 4) };
        for (Figure figure : figures) figure.afficherDetails();
    }
}
