import java.util.Scanner;
public class td {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez le message: ");
        String message = sc.nextLine();
        while (!message.equals("lu et approuve")){
            System.out.println("Entrez un autre message: ");
            message = sc.nextLine();
        }
        System.out.println("Bonne reponse");
    sc.close();}
} 
