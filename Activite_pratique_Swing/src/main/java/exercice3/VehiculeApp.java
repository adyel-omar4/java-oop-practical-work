package exercice3;

public class VehiculeApp {
    public static void main(String[] args) {
        Vehicule[] vehicules = {
            new Voiture("Voiture", 180000, "Berline", 2024),
            new Moto("Moto", 65000, "Yamaha", 600),
            new Avion("Avion", 95000000, "Royal Air Maroc", 900)
        };

        for (Vehicule vehicule : vehicules) {
            System.out.println("\n------------------------------");
            vehicule.afficherInformations();
            vehicule.emettreSon();
        }
    }
}
