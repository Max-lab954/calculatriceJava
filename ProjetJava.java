
import java.util.Scanner;

public class ProjetJava {
public static void main(String[]args){
System.out.println("Bienvenue dans ma calculatrice");
System.out.println("    ");
        
        Scanner sc = new Scanner(System.in);
        String recommencer = "oui";
        
        while (recommencer.equals("oui")) {;
        
        // Premier nombre 
        System.out.println("Entre le premier nombre :");
        int nb1 = sc.nextInt();
        
        System.out.println("    ");
        
        // Deuxieme nombre
        System.out.println("Entre le deuxieme nombre :"); 
        int nb2 = sc.nextInt();
        sc.nextLine();
        
        System.out.println("    ");
        
        System.out.println("Tu as choisi "+ nb1 + " et "+ nb2);
        
        // Calculatrice 
        
        //Addition
        System.out.println("Choisi l'operation a faire : +  -  *  / ");
        String ope= sc.nextLine(); 
        
        int res =0;
        boolean calculValide = true;
        
        if (ope.equals("+")){
            res=nb1+nb2;
        } else if (ope.equals("-")){
             res=nb1-nb2;
        } else if (ope.equals("*")){
            res=nb1*nb2;
        } else if (ope.equals("/")){
            if (nb2==0){
                System.out.println("La division ne peut pas être effectuée");
                calculValide = false;
            } else {
                res =nb1/nb2;
            }
        }else {
              System.out.println("Cette operation n'est pas possible");
              calculValide = false;
                    }
        
        if (calculValide) {
            System.out.println("Le resultat de l'operation est " + res);
        } 
        System.out.println("    ");
            System.out.println("Veux-tu refaire un calcul ? (oui / non)");
            recommencer = sc.nextLine();
    }    
            System.out.println("Merci et a bientot dans ma calculatrice !");
    
        }      
        
}

