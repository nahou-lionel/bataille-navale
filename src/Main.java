//import java.awt.FlowLayout;
import java.util.Arrays;
import java.util.Scanner;

//import javax.swing.JFrame;

import model.*;
//import vue.PanelMer;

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
            int valeurSaisie =  scanner.nextInt();
            while(valeurSaisie>=mer1.getGrilleBateau().length){
                System.out.println("Entrez une valeur inférieur à la taille de la grille : ");
                valeurSaisie = scanner.nextInt();
            }
            longueurs[i] =valeurSaisie;
        }

        //Tri des longueurs
        Arrays.sort(longueurs);

    

        Joueur joueur1 = new Humain("Joueur 1", mer1);
        Joueur joueur2 = new Humain("Joueur 2", mer2);


        Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);

        Orchestrateur orchestrateur = new Orchestrateur(partie);
         //Pour tester  le panelMer
         /* 
         JFrame frame = new JFrame();
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setTitle("test");
         frame.setSize(800, 600);
         frame.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));
         PanelMer mer = new PanelMer(mer1,true);
         frame.add(mer);
         frame.setVisible(true);
          */
        orchestrateur.jouer();
        scanner.close();
    }
}
