public class CarteBancaire implements Paiement {
        /* On ne garde jamais le numéro complet : seulement une version masquée.
       C'est une bonne pratique de sécurité, un vrai système n'affiche pas le numéro en entier. */
    private String numeroMasque;

    public CarteBancaire(String numero) {
            /* Le numéro doit avoir au moins 4 caractères, car on en garde les 4 derniers */
        if (numero == null || numero.length() < 4) {
            throw new IllegalArgumentException("ERREUR : Numéro de carte invalide");
        }
                /* substring(length - 4) récupère les 4 derniers caractères du numéro */
        
        this.numeroMasque = "**** **** **** " + numero.substring(numero.length() - 4);
    }

    @Override
    public boolean payer(double montant) {

/* Simulation --> on n'a pas de vraie banque :) donc le paiement est toujours accepté
       On affiche juste le montant et la carte masquée. */  
        
        System.out.println("Paiement de " + montant + " EUR avec la carte " + numeroMasque);
        return true; // simulation--> le paiement est toujours accepté true 
    }
}
