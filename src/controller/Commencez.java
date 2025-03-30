package controller;

// import java.awt.FlowLayout;
import java.awt.event.*;
import java.io.IOException;
import javax.swing.*;

import model.Humain;
import model.JoueurAleatoire;
import model.Mer;
import model.Orchestrateur;
import model.Partie;
import vue.PanelJeu;
//import model.Partie;
import vue.PanelApp;
import vue.PanelMer;
import vue.PanelProba;

public class Commencez implements ActionListener {
    private JFrame frame;

    public Commencez(JFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
       
        String nomJoueur = JOptionPane.showInputDialog(frame, "Entrez votre nom de joueur");

        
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
        JOptionPane.showMessageDialog(null, "Joueur enregistré avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
        afficherZoneJeu(nomJoueur);
    }

    // Méthode  pour revenir au  PanelDepart
    private void revenirPanelDepart() throws IOException {
        frame.setContentPane(new PanelApp(frame)); 
        frame.revalidate();
        frame.repaint();
    }

    // Méthode  pour lancer le jeu
    private void afficherZoneJeu(String nomJoueur) {
        // JPanel panelApp = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        //Integer[] longueurs = {4, 3, 2};
       // Création du modèle
       int tailleGrille = 10;
       Integer[] longueurs;
       longueurs = new Integer[]{2};
        Mer mer1 = new Mer(tailleGrille);
        Mer mer2 = new Mer(tailleGrille);

        // Création des joueurs et de la partie
        Humain joueur1 = new Humain(nomJoueur, mer1);
        JoueurAleatoire joueur2 = new JoueurAleatoire("Joueur 2", mer2);
        // joueur2.setGraphiqueActif(false);
        Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);

        // Création des vues
        PanelMer panelMer1 = new PanelMer(mer1);
        PanelMer panelMer2 = new PanelMer(mer2, false);
        PanelProba panelProba = new PanelProba(joueur2);
        Orchestrateur orchestrateur = new Orchestrateur(partie);
        panelMer2.ajouterMouseListener(new MerMouseListener(panelMer2, joueur1));
        PanelJeu panelApp = new PanelJeu(orchestrateur,panelMer1,panelMer2,panelProba,frame);
        frame.setContentPane(panelApp);
        frame.repaint();
        frame.revalidate();
    }
}
