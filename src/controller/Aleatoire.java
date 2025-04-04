package controller;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import model.*;
import vue.PanelJeu;

/**
 * Classe contrôleur permettant de gérer le placement aléatoire des bateaux sur la grille.
 * Cette classe implémente l'interface ActionListener pour réagir aux actions de l'utilisateur,
 * comme le clic sur le bouton "ALEATOIRE".
 */
public class Aleatoire implements ActionListener {
    /**
     * L'orchestrateur qui gère la partie.
     */
    private Orchestrateur orchestrateur;

    /**
     * Le panneau de jeu associé.
     */
    private PanelJeu panelApp;

    /**
     * Constructeur de la classe Aleatoire.
     *
     * @param orchestrateur L'orchestrateur de la partie.
     * @param panelApp      Le panneau de jeu associé.
     */
    public Aleatoire(Orchestrateur orchestrateur, PanelJeu panelApp) {
        this.orchestrateur = orchestrateur;
        this.panelApp = panelApp;
    }

    /**
     * Méthode appelée lorsqu'une action est effectuée (par exemple, un clic sur le bouton "ALEATOIRE").
     * Gère le placement aléatoire des bateaux sur la grille et met à jour l'interface utilisateur
     * avec les coordonnées et orientations des bateaux placés.
     *
     * @param e L'événement déclenché par l'action.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Vider la grille et la flotte du joueur
        orchestrateur.getPartie().getJoueur1().getMer().vider();
        orchestrateur.getPartie().getJoueur1().getFlotte().clear();

        // Placer les bateaux aléatoirement
        orchestrateur.getPartie().getJoueur1().placerBateauxAleatoirement(orchestrateur.getPartie().getLongueurs());

        // Mettre à jour le nombre de bateaux placés
        panelApp.setNbPlace(orchestrateur.getPartie().getJoueur1().getFlotte().size());

        // Récupérer les bateaux placés
        List<Bateau> bateauxPlaces = orchestrateur.getPartie().getJoueur1().getFlotte();

        // Listes pour stocker les champs texte et combobox
        List<JTextField> textFields = new ArrayList<>();
        List<JComboBox<?>> comboBoxes = new ArrayList<>();

        // Parcourir les composants du panneau de placement des bateaux
        for (Component comp : panelApp.getPanelPlaceBateau().getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                JTextField textField = null;
                JComboBox<?> comboBox = null;

                for (Component innerComp : panel.getComponents()) {
                    if (innerComp instanceof JTextField) {
                        textField = (JTextField) innerComp;
                        innerComp.setEnabled(true);
                    }
                    if (innerComp instanceof JComboBox) {
                        comboBox = (JComboBox<?>) innerComp;
                        innerComp.setEnabled(true);
                    }
                }

                // Si on a trouvé à la fois un JTextField et un JComboBox dans ce panel
                if (textField != null && comboBox != null) {
                    textFields.add(textField);
                    comboBoxes.add(comboBox);
                }
            }
        }

        // Remplir les TextFields et ComboBoxes avec les données des bateaux
        for (int i = 0; i < bateauxPlaces.size() && i < textFields.size(); i++) {
            Bateau bateau = bateauxPlaces.get(i);
            Position position = bateau.getP();
            boolean estHorizontal = bateau.getOrientation();

            // Convertir les indices numériques en notation de jeu (ex: A1, B5, etc.)
            char colonne = (char) ('A' + position.getColonne());
            int ligne = position.getLigne();

            // Définir le texte des coordonnées
            textFields.get(i).setText(ligne + "" + colonne);

            // Définir l'orientation dans la ComboBox (H ou V)
            comboBoxes.get(i).setSelectedItem(estHorizontal ? "H" : "V");
        }
    }

    /**
     * Retourne le panneau de jeu associé.
     *
     * @return Le panneau de jeu.
     */
    public PanelJeu getPanelApp() {
        return this.panelApp;
    }
}