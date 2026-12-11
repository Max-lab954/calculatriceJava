
import java.util.Scanner;

public class ProjetJava {
public static void main(String[]args){
System.out.println("Bienvenue dans ma calculatrice");
System.out.println("    ");
        
        Scanner sc = new Scanner(System.in);
        String recommencer = "oui";
        
        while (recommencer.equals("oui")) { // Boucle infinie tant que le joueur souhaite faire des calculs 
        
        // Premier nombre 
        System.out.println("Entre le premier nombre :"); // Scanner pour connaitre le premier nombre choisi
        int nb1 = sc.nextInt();
        
        System.out.println("    "); // Espace pour aerer la console
        
        // Deuxieme nombre
        System.out.println("Entre le deuxieme nombre :"); // Scanner pour connaitre le deuxième nombre choisi
        int nb2 = sc.nextInt();
        sc.nextLine();
        
        System.out.println("    ");
        
        System.out.println("Tu as choisi "+ nb1 + " et "+ nb2); // Indiquer son choix au joueur
        
        // Calculatrice 
        
        //Addition
        System.out.println("Choisi l'operation a faire : +  -  *  / %");
        String ope= sc.nextLine(); 
        
        int res =0; // Initialement le résultat vaut 0
        boolean calculValide = true; // Booléen pour s'assurer que le calcul est faisable
        
        if (ope.equals("+")){
            res=nb1+nb2;
        } else if (ope.equals("-")){
             res=nb1-nb2;
        } else if (ope.equals("*")){
            res=nb1*nb2;
        } else if (ope.equals("/")){
            if (nb2==0){ // Un nombre ne peut pas être divisé par 0
                System.out.println("La division ne peut pas être effectuée");
                calculValide = false; // Donc le calcul ne peut pas être fait
            } else {
                res =nb1/nb2;
            }} else if (ope.equals("%")) {
    if (nb2 == 0) { // Un nombre n'est toujours pas divisible par 0
        System.out.println("Le modulo par zéro n'est pas possible");
        calculValide = false;
    } else {
        res = nb1 % nb2;
    }

        }else {
              System.out.println("Cette operation n'est pas possible"); // Si le joueur demande une opération qui n'est pas dans la liste
              calculValide = false;
                    }
        
        if (calculValide) {
            System.out.println("Le resultat de l'operation est " + res);
        } 
        System.out.println("    ");
            System.out.println("Veux-tu refaire un calcul ? (oui / non)"); // Pour que la boucle recommence
            recommencer = sc.nextLine();
    }    
            System.out.println("Merci et a bientot dans ma calculatrice !"); // Si le joueur choisi non
    
        }      
        
}

