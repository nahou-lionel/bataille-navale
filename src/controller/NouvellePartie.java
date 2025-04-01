package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;

import model.*;
import vue.*;

public class NouvellePartie implements ActionListener {

    private Orchestrateur orchestrateur;
    private JFrame frame;

    public NouvellePartie(Orchestrateur orchestrateur, JFrame frame) {
        this.orchestrateur = orchestrateur;
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            // Recrée les mers
            Mer mer1 = new Mer(10);
            Mer mer2 = new Mer(10);

            // Recrée les joueurs
            String nom = orchestrateur.getPartie().getJoueur1().getNom();
            Humain joueur1 = new Humain(nom, mer1);
            Joueur joueur2 = new JoueurAleatoire("Joueur 2", mer2);

            // Recrée la partie et l’orchestrateur
            Partie nouvellePartie = new Partie(joueur1, joueur2, 10, orchestrateur.getPartie().getLongueurs());
            Orchestrateur nouvelOrchestrateur = new Orchestrateur(nouvellePartie);

            // Recrée les vues
            PanelMer panel1 = new PanelMer(mer1);
            PanelMer panel2 = new PanelMer(mer2, false);
            panel2.ajouterMouseListener(new MerMouseListener(panel2, joueur1));
            PanelProba panelProba = new PanelProba((JoueurAleatoire) joueur2);

            // Recrée l’écran de jeu
            PanelJeu panelJeu = new PanelJeu(nouvelOrchestrateur, panel1, panel2, panelProba, frame);
            frame.setContentPane(panelJeu);
            frame.revalidate();
            frame.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
