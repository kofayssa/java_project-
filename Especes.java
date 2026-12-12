/* "implements Paiement cette classe respecte le contrat de l'interface
   donc elle est obligée de définir payer() :)*/
public class Especes implements Paiement {
    /* Argent inséré dans la machine. Private : on ne le modifie que via les méthodes de la classe:)*/
    private double soldeInsere;

    /* Constructeur : on vérifie que le montant n'est pas négatif :) avant de le stocker */
    public Especes(double soldeInsere) {
        if (soldeInsere < 0) {
            throw new IllegalArgumentException("ERREUR : Le montant doit être positif");
        }
        this.soldeInsere = soldeInsere;
    }

    /* Le paiement réussit:) seulement si l'argent inséré couvre le prix:)
       Dans ce cas on retire le prix du solde:{ sinon on ne touche à rien. */
    @Override
    public boolean payer(double montant) {
        if (soldeInsere >= montant) {
            soldeInsere -= montant;
            return true;
        }
        return false;
    }

    /* Ce qui reste dans le solde après l'achat est rendu au client.
       On le copie dans "monnaie" avant de remettre le solde à 0, sinon on perdrait la valeur
       et le client pourrait récupérer la même monnaie plusieurs fois. */
    public double rendreMonnaie() {
        double monnaie = soldeInsere;
        soldeInsere = 0;
        return monnaie;
    }

    /* Getter : permet de lire (setter modif) le solde sans pouvoir le modifier directement */
    public double getSoldeInsere() {
        return soldeInsere;
    }
}
