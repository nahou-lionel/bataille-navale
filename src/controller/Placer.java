package controller;

import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.ActionEvent;
import model.Orchestrateur;
import java.util.*;
import model.*;
import vue.PanelJeu;

public class Placer implements ActionListener {
    private Orchestrateur orchestrateur;
   
    private int taille;
    private PanelJeu panelApp;
    
    private JComboBox<String> comboOrientation;
    private JTextField entrer;
    public Placer(Orchestrateur orchestrateur, int taille, PanelJeu panelApp, JComboBox<String> comboOrientation,JTextField entrer){
        this.orchestrateur = orchestrateur;
        this.taille = taille;
        this.panelApp = panelApp;
        this.comboOrientation = comboOrientation;
        this.entrer = entrer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        boolean horizontal = comboOrientation.getSelectedItem().equals("H");
        String saisie = entrer.getText().trim();
        saisie = saisie.toUpperCase();
        char [] carac = saisie.toCharArray();
        if(saisie.length()!=2){
            JOptionPane.showMessageDialog(null, "Mauvaise combinaison de cellule","Cellule incorrecte",JOptionPane.ERROR_MESSAGE);
        }
        else{
            // Si il y avait des ref dans la grille du bateau de taille n
            int nbPlace = panelApp.getNbPlace();
            List<Bateau> bateaux = orchestrateur.getPartie().getJoueur1().getFlotte();
            boolean existe = false;
            Bateau bat = null;
            for (Bateau b : bateaux) {
                if (b.getLongueur() == taille) {
                    orchestrateur.getPartie().getJoueur1().retirerBateau(b);
                    existe = true;
                    bat = b;
                    break;
                }
            }

            int ligne = carac[0] -'0';
            int colonne = carac[1] - 'A';
            if (orchestrateur.getPartie().getJoueur1().placerBateau(taille, new Position(ligne, colonne), horizontal)) {
                if (!existe) {
                    panelApp.setNbPlace(nbPlace + 1);
                }
            } else {
                //Si le bateau existe deja et qu'il n'a pas pu etre placé on garde sa position initiale
                if (existe) {
                    orchestrateur.getPartie().getJoueur1().placerBateau(bat.getLongueur(), bat.getP(), bat.getOrientation());
                }
                JOptionPane.showMessageDialog(null, "Position impossible!", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }
}
