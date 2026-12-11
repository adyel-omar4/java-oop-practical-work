package exercice7;

public class Commande {
    private final double montant;
    private final Paiement paiement;

    public Commande(double montant, Paiement paiement) {
        if (montant <= 0) throw new IllegalArgumentException("Le montant doit être positif.");
        if (paiement == null) throw new IllegalArgumentException("Le moyen de paiement est obligatoire.");
        this.montant = montant;
        this.paiement = paiement;
    }

    public void processPayment() {
        System.out.printf("Traitement de la commande : %.2f DH%n", montant);
        paiement.effectuerPaiement(montant);
    }
}
