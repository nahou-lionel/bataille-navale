import java.util.Arrays;
import java.util.Scanner;

import model.*;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] longueurs;

        System.out.println("Entrez la taille de la grille : ");
        int tailleGrille = scanner.nextInt();

        Mer mer1 = new Mer(tailleGrille);
        Mer mer2 = new Mer(tailleGrille);

        System.out.println("Entrez le nombre de bateaux : ");
        int nbBateaux = scanner.nextInt();
        longueurs = new int[nbBateaux];
        for (int i = 0; i < nbBateaux; i++) {
            System.out.println("Entrez la longueur du bateau " + (i + 1) + " : ");
            longueurs[i] = scanner.nextInt();
        }

        //Tri des longueurs
        Arrays.sort(longueurs);

    

        Joueur joueur1 = new Humain("Joueur 1", mer1);
        Joueur joueur2 = new Humain("Joueur 2", mer2);


        Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);

        Orchestrateur orchestrateur = new Orchestrateur(partie);

        orchestrateur.jouer();

        scanner.close();
    }
}
