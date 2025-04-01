package controller;

import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.ActionEvent;
import model.Orchestrateur;
import model.Position;
import vue.PanelJeu;

public class Placer implements ActionListener {
    private Orchestrateur orchestrateur;
   
    private int taille;
    private PanelJeu panelApp;
    private JSpinner spinnerLigne;
    private JSpinner spinnerColonne;
    private JComboBox<String> comboOrientation;
    public Placer(Orchestrateur orchestrateur, int taille, PanelJeu panelApp, JSpinner spinnerLigne, JSpinner spinnerColonne, JComboBox<String> comboOrientation){
        this.orchestrateur = orchestrateur;
        this.taille = taille;
        this.panelApp = panelApp;
        this.spinnerLigne = spinnerLigne;
        this.spinnerColonne = spinnerColonne;
        this.comboOrientation = comboOrientation;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int ligne = (Integer) spinnerLigne.getValue();
        int colonne = (Integer) spinnerColonne.getValue();
        boolean horizontal = comboOrientation.getSelectedItem().equals("H");
    
        if (orchestrateur.getPartie().getJoueur1().placerBateau(taille, new Position(ligne, colonne), horizontal)) {
            panelApp.ajouterNbPlace(1);
        } else {
            JOptionPane.showMessageDialog(null, "Position impossible!", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
    
 
  
}
