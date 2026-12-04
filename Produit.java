public class Produit{
    private String code;
    private String nom;
    private float prix; /*Nombre décimal pour des prix avec des centimes */
    private int quantite; 
    /*J'ai voulu créer des boisson et Snack en héritage, 
    mais je pense qu'on n'aura pas besoin si on  ne veut 
    pas ajouter plus de précision sur les produits en eux-même.*/

    /*Constructeur */
    public Produit(String code, String nom, float prix, int quantite){
        setCode(code);
        setNom(nom);
        setPrix(prix);
        setQuantite(quantite);
    }

    /*Getters et Setters */ /*Tout ce qui est dans cette section permettent juste de définir les "règles des attribuent". Contrairement aux méthodes, il faut pas les 'utiliser' dans les autres classes.*/
    public String getCode(){
        return code;
    }

    public void setCode(String code){
        if (code != null && code.matches("[A-Z][0-9]")) {
            this.code = code;
        }
        else {
            throw new IllegalArgumentException("ERREUR : Il faut un code qui commence par une lettre majuscule suivi d'un chiffre");
        }
    }

    public String getnom(){
        return nom;
    }

    public void setNom(String nom){
        if (nom != null && !nom.isBlank() && nom instanceof String){
            this.nom = nom; 
        }
        else {
            throw new IllegalArgumentException("ERREUR : Le nom doit être une chaîne de caractère.");
        }
    }

    public float getPrix(){
        return prix;
    }

    public void setPrix(float prix){
        if (prix > 0){
            this.prix = prix;
        }
        else {
            throw new IllegalArgumentException("ERREUR : Le prix doit être strictement positif");
        }
    }
    
    public int getQuantite(){
        return quantite;
    }

    public void setQuantite(int quantite){
        if (quantite >= 0){
            this.quantite = quantite;
        }
        else {
            throw new IllegalArgumentException("ERREUR : La quantité entrée doit être positive");
        }
    }

        /*Methodes */
    /*Indique l'etat disponible ou non */
    public boolean estDisponible(){ /*Peut être utilisé dans la classe distributeur/affichage pour indiquer si un produit est disponible ou non.*/
        if (quantite > 0){
            return true;
        }
        else {
            return false;
        }
    }

    public boolean decrementerStock(){ /*Peut être utilisé dans la classe distributeur pour faire la décrémentation du stock d'un produit après un achat. */
        if (estDisponible()){
            quantite = quantite - 1;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean reapprovisionner(int ajout){ /*Peut être réutilisé dans la classe du fournisseur pour reajouter du stock. */
        if (ajout > 0) {
            quantite = quantite + ajout;
            return true;
        }
        else {
            throw new IllegalArgumentException("ERREUR : Il faut que 'ajout' soit positif strictement");
        }
    }

    @Override 
    public String toString(){ /*Cette méthode peut être réutilisé je pense dans la classe distributeur pour afficher les produits disponibles dans la machine.*/
        return "[" + code + "] " + nom + " - " + prix + " EUR (Stock : " + quantite + ")";
    }  
}
