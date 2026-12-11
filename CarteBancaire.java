public class CarteBancaire implements Paiement {
    private String numeroMasque;

    public CarteBancaire(String numero) {
        if (numero == null || numero.length() < 4) {
            throw new IllegalArgumentException("ERREUR : Numéro de carte invalide");
        }
        this.numeroMasque = "**** **** **** " + numero.substring(numero.length() - 4);
    }

    @Override
    public boolean payer(double montant) {
        System.out.println("Paiement de " + montant + " EUR avec la carte " + numeroMasque);
        return true; // simulation : le paiement est toujours accepté
    }
}
