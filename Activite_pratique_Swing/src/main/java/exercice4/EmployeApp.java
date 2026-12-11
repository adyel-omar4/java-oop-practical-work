package exercice4;

public class EmployeApp {
    public static void main(String[] args) {
        Employe ingenieur = new Ingenieur("Amrani", "Sara", "sara@example.com", "0600000001", 12000, "Cloud");
        Employe manager = new Manager("Bennani", "Yassine", "yassine@example.com", "0600000002", 15000, "IT");
        ingenieur.afficherInformations();
        System.out.println("\n------------------------------");
        manager.afficherInformations();
    }
}
