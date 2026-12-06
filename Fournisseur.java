public class Fournisseur {
    private String nom;
    private String prenom;
    private String code;

    public Fournisseur ( String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.code = "06122026"; /*J'ai utilise string sinon ca me convertissait en octet.... */
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getCode(){
        return code;
    }
}
