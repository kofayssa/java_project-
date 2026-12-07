import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    /* Définir si l'utilisateur est un fournisseur ou un client */
    Scanner scanner = new Scanner(System.in);
    System.out.println("Qui êtes-vous ? (Répondez (F) pour fournisseur et (C) pour client)");
    String reponse = scanner.nextLine();

    while (!reponse.equals("F") && !reponse.equals("C")) {
        System.out.println("Réponse non valide. Veuiller répondez (F) pour fournisseur et (C) pour client : ");
        reponse = scanner.nextLine();
      }
    /* L'utisateur est un fournisseur, on procède à l'authentification grâce au code fournisseur */
    if (reponse.equals("F")) {
      /* On demande d'abord l'identité du fournisseur */
      System.out.println("Bienvenue dans l'espace fournisseur. Entrez votre nom : ");
      String nom = scanner.nextLine();
      System.out.println("Entrez votre prénom : ");
      String prenom = scanner.nextLine();
      Fournisseur fournisseur = new Fournisseur(nom, prenom);
      /* On demande à l'utilisateur d'entrer le code fournisseur */
      System.out.print("Dernière étape de vérification : Veuillez entrer le code fournisseur : ");
      String code = scanner.nextLine();

      /* Code incorrect */
      while (!code.equals(fournisseur.getCode())) {
          System.out.println("Le code est incorrecte. Veuillez entrer le bon code pour accéder à l'espace fournisseur : ");
          code = scanner.nextLine();
        }
      if (code.equals(fournisseur.getCode())) {/* Code correct, l'utilisateur accède à l'espace fournisseur. */
        System.out.println("Bienvenue" + " " + fournisseur.getNom() + " " + fournisseur.getPrenom() + " dans l'espace fournisseur. Vous pouvez maintenant effectuer vos modifications sur la liste des produits et leur stock");
        System.out.println("Voici la liste des produits et leurs stocks : ");

        System.out.println("Souhaitez vous effectuer une modification ? (Répondez (O) pour oui et (N) pour non) : ");
        String reponse2 = scanner.nextLine();

        while (!reponse2.equals("N")) { /*Le programme répète tant que le fournisseur n'a pas choisi de quitter */
        /* Les modifications possibles : ajouter/ supprimer un produit et modifier le stock d'un produit */
        System.out.println("Souhaitez vous ajouter ou supprimer ou modifier un produit ? (Répondez (A) pour ajouter, (S) pour supprimer, (M) pour modifier et (P) pour aucun des choix)) : ");
        String reponse3 = scanner.nextLine();
        /*Le fournisseur veut ajouter un produit */
        if (reponse3.equals("A")) {
          System.out.println("Entrez le code du produit : ");
          String codeProduit = scanner.nextLine();
          System.out.println("Entrez le nom du produit : ");
          String nomProduit = scanner.nextLine();
          System.out.println("Entrez le prix du produit : ");
          float prixProduit = scanner.nextFloat();
          System.out.println("Entrez la quantité du produit : ");
          int quantiteProduit = scanner.nextInt();
          Produit produit = new Produit(codeProduit, nomProduit, prixProduit, quantiteProduit);

        /*Le fournisseur veut supprimer un produit */
        } else if (reponse3.equals("S")) {
          System.out.println("Entrez le nom du produit à supprimer : ");
          String nomProduit = scanner.nextLine();
          /* !!! À voir comment supprimer !!! */
        } else if (reponse3.equals("M")){ /*Le fournisseur veut modifier un produit */
          System.out.println("Entrez le nom du produit à modifier : ");
            String nomProduit = scanner.nextLine();
            System.out.println("Entrez la nouvelle quantité du produit : ");
            int quantiteProduit = scanner.nextInt();
            /* !!! À voir comment modifier !!! */
        } else if (reponse3.equals("P")) { /*Le fournisseur choisit de ne rien faire */
          break; /* On sort de la boucle quand le fournisseur décide de ne plus modifier */
        }
        } 
        System.out.println("Vous avez choisi de ne pas modifier la liste de produit. Vous pouvez maintenant quitter l'espace fournisseur. ");
      }
    } else if (reponse.equals("C")) { /* L'utilisateur est un client */
      System.out.println("Bienvenue dans l'espace client. Vous pouvez maintenant consulter la liste des produits et leur stock");
    }
    scanner.close();
  }
}
