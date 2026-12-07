import java.util.Scanner;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    ArrayList<Produit> Produits = new ArrayList<>(); /* Initialisation de la liste des produits */
    Produit prod = new Produit("A1", "Chocolat", 2.5f, 10); /*On crée un objet de la class Produit */
    Produits.add(prod); /* On ajoute le produit à la liste */
    prod = new Produit("A2", "Chips", 1.5f, 5); /*On crée un objet de la class Produit, j'ai gardé la même variable comme ca on n'a pas à créer à chaque fois, vue qu'on ne le réutilisara pas */
    Produits.add(prod); /* On ajoute le produit à la liste */
    prod = new Produit("A3", "Soda", 1.0f, 0); /*On crée un objet de la class Produit */
    Produits.add(prod); /* On ajoute le produit à la liste */

    /* Définir si l'utilisateur est un fournisseur ou un client */
    Scanner scanner = new Scanner(System.in);
    System.out.println("Qui êtes-vous ? (Répondez (F) pour fournisseur et (C) pour client)");
    String reponse = scanner.nextLine();

    while (!reponse.equals("F") && !reponse.equals("C")) { /* Tant qu'on n'a pas une réponse valide, le programme doit continuer */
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
      while (!code.equals(fournisseur.getCode())) { /* Tant que le code est incorrect, on redemande */
          System.out.println("Le code est incorrecte. Veuillez entrer le bon code pour accéder à l'espace fournisseur : ");
          code = scanner.nextLine();
        }

      /* Code correct, l'utilisateur accède à l'espace fournisseur. */
      if (code.equals(fournisseur.getCode())) {
        System.out.println("Bienvenue" + " " + fournisseur.getNom() + " " + fournisseur.getPrenom() + " dans l'espace fournisseur. Vous pouvez maintenant effectuer vos modifications sur la liste des produits et leur stock");
        System.out.println("Voici la liste des produits et leurs stocks : " + Produits);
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
          prod = new Produit(codeProduit, nomProduit, prixProduit, quantiteProduit); /*On crée un objet de la class Produit */
          Produits.add(prod); /* On ajoute le produit à la liste */
          System.out.println("Le produit a été ajouté à la liste. Voici la liste des produits et leurs stocks : " + Produits);
        
        /*Le fournisseur veut supprimer un produit */
        } else if (reponse3.equals("S")) { /*reste à compléter......*/
          System.out.println("Entrez le code du produit à suppriner : ");
          String codeProduit = scanner.nextLine();
          System.out.println("Entrez le nom du produit à supprimer : ");
          String nomProduit = scanner.nextLine();
          System.out.println("Entrez le prix du produit à suppriner : ");
          float prixProduit = scanner.nextFloat();
          System.out.println("Entrez la quanntié restante du produit à suppriner : ");
          int quantiteProduit = scanner.nextInt();
          prod = new Produit(codeProduit, nomProduit, prixProduit, quantiteProduit); /*On crée un objet de la class Produit */
          if (Produits.contains(prod)) { /*On vérifie si le produit existe dans la liste Produits */
            Produits.remove(prod); /* On retrouve le produti dans la liste. On supprime le produit de la liste */
            System.out.println("Le produit a été supprimé de la liste. Voici la liste des produits et leurs stocks : " + Produits);
          } else { /*Si on ne trouve pas le produit dans la liste */
            System.out.println("Le produit n'existe pas dans la liste.");/* On affiche ce message */
          }
        
        /*Le fournisseur veut modifier la quantité d'un produit */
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
