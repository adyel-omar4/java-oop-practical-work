package exercice7;

public class PaiementApp {
    public static void main(String[] args) {
        Commande carte = new Commande(1500, new CarteCredit("1234567890123456"));
        Commande paypal = new Commande(2500, new PayPal("client@example.com"));
        System.out.println("========== CARTE ==========");
        carte.processPayment();
        System.out.println("\n========== PAYPAL ==========");
        paypal.processPayment();
    }
}
