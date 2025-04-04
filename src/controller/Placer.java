package controller;

import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.ActionEvent;
import model.Orchestrateur;
import java.util.*;
import model.*;
import vue.PanelJeu;

/**
 * Classe contrôleur permettant de gérer le placement des bateaux sur la grille.
 * Cette classe implémente l'interface ActionListener pour réagir aux actions de l'utilisateur.
 */
public class Placer implements ActionListener {
    /**
     * L'orchestrateur qui gère la partie.
     */
    private Orchestrateur orchestrateur;

    /**
     * La taille du bateau à placer.
     */
    private int taille;

    /**
     * Le panneau de jeu associé.
     */
    private PanelJeu panelApp;

    /**
     * La liste déroulante permettant de choisir l'orientation du bateau.
     */
    private JComboBox<String> comboOrientation;

    /**
     * Le champ de texte permettant de saisir la position du bateau.
     */
    private JTextField entrer;

    /**
     * Constructeur de la classe Placer.
     *
     * @param orchestrateur    L'orchestrateur de la partie.
     * @param taille           La taille du bateau à placer.
     * @param panelApp         Le panneau de jeu associé.
     * @param comboOrientation La liste déroulante pour choisir l'orientation du bateau.
     * @param entrer           Le champ de texte pour saisir la position du bateau.
     */
    public Placer(Orchestrateur orchestrateur, int taille, PanelJeu panelApp, JComboBox<String> comboOrientation, JTextField entrer) {
        this.orchestrateur = orchestrateur;
        this.taille = taille;
        this.panelApp = panelApp;
        this.comboOrientation = comboOrientation;
        this.entrer = entrer;
    }

    /**
     * Méthode appelée lorsqu'une action est effectuée (par exemple, un clic sur le bouton "PLACER").
     * Gère le placement du bateau sur la grille en fonction des données saisies par l'utilisateur.
     *
     * @param e L'événement déclenché par l'action.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        boolean horizontal = comboOrientation.getSelectedItem().equals("H");
        String saisie = entrer.getText().trim();
        saisie = saisie.toUpperCase();
        char[] carac = saisie.toCharArray();

        // Vérifie si la saisie est valide
        if (saisie.length() != 2) {
            JOptionPane.showMessageDialog(null, "Mauvaise combinaison de cellule", "Cellule incorrecte", JOptionPane.ERROR_MESSAGE);
        } else {
            // Si un bateau de la même taille existe déjà dans la grille
            int nbPlace = panelApp.getNbPlace();
            List<Bateau> bateaux = orchestrateur.getPartie().getJoueur1().getFlotte();
            boolean existe = false;
            Bateau bat = null;

            // Recherche d'un bateau existant de la même taille
            for (Bateau b : bateaux) {
                if (b.getLongueur() == taille) {
                    orchestrateur.getPartie().getJoueur1().retirerBateau(b);
                    existe = true;
                    bat = b;
                    break;
                }
            }

            // Conversion des coordonnées
            int ligne = carac[0] - '0';
            int colonne = carac[1] - 'A';

            // Tentative de placement du bateau
            if (orchestrateur.getPartie().getJoueur1().placerBateau(taille, new Position(ligne, colonne), horizontal)) {
                if (!existe) {
                    panelApp.setNbPlace(nbPlace + 1);
                }
            } else {
                // Si le bateau existe déjà et qu'il n'a pas pu être placé, on restaure sa position initiale
                if (existe) {
                    orchestrateur.getPartie().getJoueur1().placerBateau(bat.getLongueur(), bat.getP(), bat.getOrientation());
                }
                JOptionPane.showMessageDialog(null, "Position impossible!", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}