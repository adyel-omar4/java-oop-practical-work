package exercice7;

public class PayPal extends Paiement {
    private final String email;

    public PayPal(String email) { this.email = email; }

    @Override
    public void effectuerPaiement(double montant) {
        System.out.printf("Paiement de %.2f DH effectué via PayPal (%s).%n", montant, email);
    }
}
