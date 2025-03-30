package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import model.Orchestrateur;
import model.Position;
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
        if(panelApp.getNbPlace()!=0){
             JOptionPane.showMessageDialog(
                null,
                "Votre mer doit être vide pour utiliser cette option",
                "Placement aléatoire imossible",
                JOptionPane.ERROR_MESSAGE
            );
        }
        orchestrateur.getPartie().getJoueur1().placerBateau(5, new Position(0, 9), false);
		orchestrateur.getPartie().getJoueur1().placerBateau(4, new Position(5, 3), true);
		orchestrateur.getPartie().getJoueur1().placerBateau(3, new Position(4, 1), true);
		orchestrateur.getPartie().getJoueur1().placerBateau(3, new Position(3, 6), true);
		orchestrateur.getPartie().getJoueur1().placerBateau(2, new Position(0, 0), false);
		orchestrateur.getPartie().getJoueur1().placerBateau(2, new Position(9, 5), true);
        panelApp.ajouterNbPlace(6);
        panelApp.demarrerPartie();
    }

    public PanelJeu getPanelApp(){
        return this.panelApp;
    }
}
