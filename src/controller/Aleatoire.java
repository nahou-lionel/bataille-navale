package controller;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.*;

import java.util.List;


import model.*;
import vue.PanelJeu;

public class Aleatoire implements ActionListener{
    private Orchestrateur orchestrateur;
    private PanelJeu panelApp;
    public Aleatoire (Orchestrateur orchestrateur,PanelJeu panelApp){
        this.orchestrateur = orchestrateur;
        this.panelApp = panelApp;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        
            orchestrateur.getPartie().getJoueur1().getMer().vider();
            orchestrateur.getPartie().getJoueur1().getFlotte().clear();

            System.out.println( Arrays.toString( orchestrateur.getPartie().getLongueurs()));

            orchestrateur.getPartie().getJoueur1().placerBateau(5, new Position(0, 9), false);
            orchestrateur.getPartie().getJoueur1().placerBateau(4, new Position(5, 3), true);
            orchestrateur.getPartie().getJoueur1().placerBateau(3, new Position(4, 1), true);
            orchestrateur.getPartie().getJoueur1().placerBateau(2, new Position(0, 0), false);

            panelApp.setNbPlace(orchestrateur.getPartie().getJoueur1().getFlotte().size());

            // Récupérer les bateaux placés
            List<Bateau> bateauxPlaces = orchestrateur.getPartie().getJoueur1().getFlotte();
            
            // Listes pour stocker les champs texte et combobox
            List<JTextField> textFields = new ArrayList<>();
            List<JComboBox<?>> comboBoxes = new ArrayList<>();

            // Pour les bateaux placés aléatoirement, recuperer les coordonnées et les remplir dans les JTextField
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
                char colonne = (char)('A' + position.getColonne());
                int ligne = position.getLigne() ;
                
                // Définir le texte des coordonnées
                textFields.get(i).setText(ligne + "" + colonne);
                
                // Définir l'orientation dans la ComboBox (H ou V)
                comboBoxes.get(i).setSelectedItem(estHorizontal ? "H" : "V");
            }
       
    }

    public PanelJeu getPanelApp(){
        return this.panelApp;
    }
}
