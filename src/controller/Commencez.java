package controller;

import java.awt.event.*;
import java.io.IOException;
import javax.swing.*;

import model.Humain;
import model.JoueurAleatoire;
import model.Mer;
import model.Orchestrateur;
import model.Partie;
import vue.PanelJeu;
import vue.PanelApp;
import vue.PanelMer;

/**
 * Classe contrôleur permettant de gérer le démarrage du jeu.
 * Cette classe implémente l'interface ActionListener pour réagir aux actions de l'utilisateur,
 * comme le clic sur le bouton "Commencer".
 */
public class Commencez implements ActionListener {
    /**
     * La fenêtre principale de l'application.
     */
    private JFrame frame;

    /**
     * Constructeur de la classe Commencez.
     *
     * @param frame La fenêtre principale de l'application.
     */
    public Commencez(JFrame frame) {
        this.frame = frame;
    }

    /**
     * Méthode appelée lorsqu'une action est effectuée (par exemple, un clic sur le bouton "Commencer").
     * Affiche une boîte de dialogue pour demander le nom du joueur, puis lance la zone de jeu.
     *
     * @param e L'événement déclenché par l'action.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String nomJoueur = JOptionPane.showInputDialog(frame, "Entrez votre nom de joueur", "Joueur 1");

        if (nomJoueur == null) {
            try {
                revenirPanelDepart();
            } catch (IOException e1) {
                e1.printStackTrace();
            }
            return;
        }

        while (nomJoueur.trim().isEmpty()) {
            nomJoueur = JOptionPane.showInputDialog(frame, "Le nom de joueur ne peut pas être vide :");
            if (nomJoueur == null) {
                try {
                    revenirPanelDepart();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
                return;
            }
        }

        afficherZoneJeu(nomJoueur);
    }

    /**
     * Méthode pour revenir au panneau d'accueil (PanelApp).
     *
     * @throws IOException Si une erreur d'entrée/sortie se produit lors du chargement des ressources.
     */
    private void revenirPanelDepart() throws IOException {
        frame.setContentPane(new PanelApp(frame));
        frame.revalidate();
        frame.repaint();
    }

    /**
     * Méthode pour lancer la zone de jeu.
     * Initialise les joueurs, la grille, et les panneaux de jeu, puis les affiche.
     *
     * @param nomJoueur Le nom du joueur humain.
     */
    public void afficherZoneJeu(String nomJoueur) {
        // Création du modèle
        int tailleGrille = 10;
        Integer[] longueurs = new Integer[]{5, 4, 3, 2};
        Mer mer1 = new Mer(tailleGrille);
        Mer mer2 = new Mer(tailleGrille);

        // Création des joueurs et de la partie
        Humain joueur1 = new Humain(nomJoueur, mer1);
        JoueurAleatoire joueur2 = new JoueurAleatoire("Ordinateur", mer2);
        Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);

        // Création des vues
        PanelMer panelMer1 = new PanelMer(mer1);
        PanelMer panelMer2 = new PanelMer(mer2, false);
        Orchestrateur orchestrateur = new Orchestrateur(partie);
        panelMer2.ajouterMouseListener(new MerMouseListener(panelMer2, joueur1));
        PanelJeu panelApp = new PanelJeu(orchestrateur, panelMer1, panelMer2, frame);
        frame.setContentPane(panelApp);
        frame.repaint();
        frame.revalidate();
    }
}