/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculateur;

import java.util.Scanner;
/**
 *
 * @author natha
 */
public class CalculateurMoyenne {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     CALCULATEUR DE MOYENNE");
        System.out.println("================================");

        
    int nombreNotes;

    do {
        System.out.print("Combien de notes souhaitez-vous saisir ? ");
        nombreNotes = scanner.nextInt();

        if (nombreNotes <= 0) {
            System.out.println("Erreur : vous devez saisir au moins une note.");
        }

    } while (nombreNotes <= 0);


        double somme = 0;

        
        for (int i = 1; i <= nombreNotes; i++) {

            double note;

            do {
                System.out.print("Entrez la note " + i + " (entre 0 et 20) : ");
                note = scanner.nextDouble();

                if (note < 0 || note > 20) {
                    System.out.println("Erreur : la note doit être comprise entre 0 et 20.");
                }

            } while (note < 0 || note > 20);

            somme += note;
        }


        double moyenne = somme / nombreNotes;

        System.out.println("--------------------------------");
        System.out.printf("Votre moyenne est : %.2f%n", moyenne);
        if (moyenne < 10) {
            System.out.println("Appreciation : Insuffisant");
        } else if (moyenne < 12) {
            System.out.println("Appreciation : Passable");
        } else if (moyenne < 14) {
            System.out.println("Appreciation : Assez bien");
        } else if (moyenne < 16) {
            System.out.println("Appreciation : Bien");
        } else {
            System.out.println("Appreciation : Très bien");
        }
        System.out.println("Nombre de notes saisies : " + nombreNotes);
        System.out.println("Merci d'avoir utilise notre calculateur !");
        System.out.println("--------------------------------");

        scanner.close();
    }
}


    

