import java.util.Scanner;

public class Fournisseur {
    private String nom;
    private String prenom;
    private int code;

    public Fournisseur ( String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.code = 06122026;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getCode(){
        return code;
    }
}