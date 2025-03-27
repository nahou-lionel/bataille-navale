import java.awt.*;
import java.util.*;

import javax.swing.*;

import model.*;
import vue.*;
import controller.*;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Integer[] longueurs;

        int tailleGrille = 10;
        //longueurs = new Integer[]{5, 4, 3, 3, 2};
        longueurs = new Integer[]{2};


        // System.out.println("Entrez la taille de la grille : ");
        // int tailleGrille = scanner.nextInt();

        // System.out.println("Entrez le nombre de bateaux : ");
        // int nbBateaux = scanner.nextInt();
        // longueurs = new Integer[nbBateaux];
        // for (int i = 0; i < nbBateaux; i++) {
        //     System.out.println("Entrez la longueur du bateau " + (i + 1) + " : ");
        //     longueurs[i] = scanner.nextInt();
        // }

        //Tri des longueurs
        Arrays.sort(longueurs,  Collections.reverseOrder());


        // Création du modèle
        Mer mer1 = new Mer(tailleGrille);
        Mer mer2 = new Mer(tailleGrille);

        // Création des joueurs et de la partie
        Humain joueur1 = new Humain("Joueur 1", mer1);
        JoueurAleatoire joueur2 = new JoueurAleatoire("Joueur 2", mer2);
        // joueur2.setGraphiqueActif(false);
        Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);

        // Création des vues
        PanelMer panelMer1 = new PanelMer(mer1);
        PanelMer panelMer2 = new PanelMer(mer2, false);
        PanelProba panelProba = new PanelProba(joueur2);
        
        // Construction de l'interface
        JFrame frame = new JFrame();
        frame.setTitle("Bataille Navale");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout());
        
        // Ajout des composants graphiques
        frame.add(panelMer1);
        panelMer2.ajouterMouseListener(new MerMouseListener(panelMer2, joueur1));
        frame.add(panelMer2);
        frame.add(panelProba);
        
        // Affichage de la frame
        frame.setVisible(true);

        // Lancement du jeu
        Orchestrateur orchestrateur = new Orchestrateur(partie);

        orchestrateur.jouer();

        scanner.close();
    }
}
