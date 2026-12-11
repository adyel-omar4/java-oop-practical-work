package exercice7;

public class CarteCredit extends Paiement {
    private final String numeroCarte;

    public CarteCredit(String numeroCarte) { this.numeroCarte = numeroCarte; }

    @Override
    public void effectuerPaiement(double montant) {
        String masque = numeroCarte.length() >= 4
                ? "**** **** **** " + numeroCarte.substring(numeroCarte.length() - 4)
                : "carte";
        System.out.printf("Paiement de %.2f DH effectué par carte (%s).%n", montant, masque);
    }
}
