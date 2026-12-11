
/*tout moyen de paiement doit avoir une méthode payer qui prend un montant et répond oui ou non*/
public interface Paiement {
    /* Retourne true si le paiement est accepté, false sinon */
    boolean payer(double montant);
}
