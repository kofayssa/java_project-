import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator; //utiliser pour comparer les éléments de la liste afin de les classés dans l'ordre des codes des produits

public class Main {    
    public static void main(String[] args) { /* Création de la liste des produits vendus */
        ArrayList<Produit> produits = new ArrayList<>();
        produits.add(new Produit("A1", "Chocolat", 2.5f, 10));
        produits.add(new Produit("A2", "Chips", 1.5f, 5));
        produits.add(new Produit("A3", "Soda", 1.0f, 0));

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qui êtes-vous ? (Répondez (F) pour fournisseur et (C) pour client)");
        String reponse = scanner.nextLine();

        /* On repose la question jusqu'à obtenir une réponse valide */
        while (!reponse.equals("F") && !reponse.equals("C")) {
            System.out.println("Réponse non valide. Veuillez répondre (F) pour fournisseur et (C) pour client : ");
            reponse = scanner.nextLine();
        }
        
        /* cas où l'utilisateur est un fournisseur */
        if (reponse.equals("F")) {
            System.out.println("Bienvenue dans l'espace fournisseur. Entrez votre nom : ");
            String nom = scanner.nextLine();
            System.out.println("Entrez votre prénom : ");
            String prenom = scanner.nextLine();
            Fournisseur fournisseur = new Fournisseur(nom, prenom);

            System.out.print("Dernière étape de vérification : Veuillez entrer le code fournisseur : ");
            String code = scanner.nextLine();

            /* vérifie la validité du code de sécurité, tant que le code est incorrecte, l'utiliisateur ne peut pas accéder à la modification
            Ici, le code est : "06122026" */
            while (!code.equals(fournisseur.getCode())) {
                System.out.println("Le code est incorrect. Veuillez entrer le bon code : ");
                code = scanner.nextLine();
            }

            /* code correcte */
            System.out.println("Bienvenue " + fournisseur.getNom() + " " + fournisseur.getPrenom()
                    + " dans l'espace fournisseur.");
            afficherProduits(produits);

            System.out.println("Souhaitez-vous effectuer une modification ? (O pour oui / N pour non) : ");
            String reponse2 = scanner.nextLine();

            while (!reponse2.equals("N")) {
                System.out.println("(A) ajouter, (S) supprimer, (M) modifier stock, (P) aucun : ");
                String reponse3 = scanner.nextLine();

                /* --- AJOUTER --- */
                if (reponse3.equals("A")) {
                    try {                               /* modif*/
                        System.out.println("Entrez le code du produit (ex: A4) : ");
                        String codeProduit = scanner.nextLine();
                        System.out.println("Entrez le nom du produit : ");
                        String nomProduit = scanner.nextLine();
                        System.out.println("Entrez le prix du produit : ");
                        float prixProduit = scanner.nextFloat();
                        System.out.println("Entrez la quantité du produit : ");
                        int quantiteProduit = scanner.nextInt();
                        scanner.nextLine(); // conserver le retour à la ligne       

                        // Vérifier que le code n'existe pas déjà          
                        if (trouverProduit(produits, codeProduit) != null) {
                            System.out.println("Un produit avec ce code existe déjà !");
                        } else {
                            produits.add(new Produit(codeProduit, nomProduit, prixProduit, quantiteProduit));
                            produits.sort(Comparator.comparing(Produit::getCode)); //Trier les produits dans l'ordre de leur code
                            System.out.println("Produit ajouté.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    afficherProduits(produits);

                /* --- SUPPRIMER --- */          
                } else if (reponse3.equals("S")) {
                    System.out.println("Entrez le code du produit à supprimer : ");
                    String codeProduit = scanner.nextLine();

                    Produit p = trouverProduit(produits, codeProduit);
                    if (p != null) {
                        produits.remove(p);
                        System.out.println("Produit \"" + p.getnom() + "\" supprimé.");
                    } else {
                        System.out.println("Aucun produit avec ce code.");
                    }
                    afficherProduits(produits);

                /* ---  le fournisseur veut modifier le stock d'un produit --- */
                } else if (reponse3.equals("M")) {
                    System.out.println("Entrez le code du produit à modifier : ");
                    String codeProduit = scanner.nextLine();
                    Produit p = trouverProduit(produits, codeProduit);
                    if (p != null) {
                        System.out.println("Entrez la nouvelle quantité : ");
                        int nouvelleQte = scanner.nextInt();
                        scanner.nextLine();
                        try {
                            p.setQuantite(nouvelleQte);
                            System.out.println("Stock mis à jour.");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Aucun produit avec ce code.");
                    }
                    afficherProduits(produits);

                } else if (reponse3.equals("P")) {
                    break;
                }

                System.out.println("Autre modification ? (O / N) : ");
                reponse2 = scanner.nextLine();
            }
            System.out.println("Vous quittez l'espace fournisseur.");

        } else if (reponse.equals("C")) {
            System.out.println("Bienvenue dans l'espace client.");
            afficherProduits(produits);
            Produit p;
            do {  /*Le client doit choisir un produit dont le stock est disponible ( > 0) */
              do { /*le client doit obligatoirement choisir un produit existant dans la liste des produits fournies */
              System.out.println("Veuillez saisir le code du produit que vous souhaitez acheter :");
              String CodeProduit = scanner.nextLine();
              p = trouverProduit(produits,CodeProduit); }
              while (p == null); }
              while (p.getQuantite() == 0);
 
              System.out.println("Montant à payer : " + p.getPrix()); /* affichage du montant à payer */
              System.out.println("Souhaitez-vous régler par Carte (C) ou par Espèce (E) ?");
              String r = scanner.nextLine();

              /* paiement par Espèce */
              if (r.equals("E")) {
                System.out.println("Insérer votre solde :");
                double solde = scanner.nextDouble();
                Especes soldeV = new Especes(solde);
                if (soldeV.payer(p.getPrix())) {
                  System.out.println("Paiement accepté");
                  System.out.println("Monnaie rendue : " + soldeV.rendreMonnaie());
                  p.decrementerStock();
                } else {
                  System.out.println("Paiement refusé");
                  System.out.println("Monnaie rendue : " + soldeV.rendreMonnaie());
                }
              
              /* paiement par Carte (on considère que le paiement par carte est toujours accepté) */
              } else if (r.equals("C")) {
                System.out.println("Entrez les numéros de votre carte bancaire : ");
                String numero = scanner.nextLine();
                CarteBancaire num = new CarteBancaire(numero);
                num.payer(p.getPrix());
                p.decrementerStock();
              }

            }



        scanner.close();
    }

    /* Recherche un produit par son code, retourne null si introuvable  (ajouter)  */
    static Produit trouverProduit(ArrayList<Produit> liste, String code) {
        for (Produit p : liste) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        return null;
    }

    /* Affiche la liste des produits pour client  */
    static void afficherProduits(ArrayList<Produit> liste) {
        System.out.println("Liste des produits :");
        for (Produit p : liste) {
            System.out.println("  " + p);
        }
    }
}
