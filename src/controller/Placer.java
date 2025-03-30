package controller;

import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import model.Orchestrateur;
import model.Position;
import vue.PanelJeu;

public class Placer implements ActionListener {
    private Orchestrateur orchestrateur;
    private int ligne;
    private int colonne;
    private boolean horizontal;
    private int taille;
    private PanelJeu panelApp;
    public Placer(Orchestrateur orchestrateur,int taille,PanelJeu panelApp){
        this.orchestrateur = orchestrateur;
        this.taille = taille;
        this.panelApp = panelApp;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        demanderConfigBateau();
       
        
    }

    private void demanderConfigBateau(){
         // 2. Spinners ligne et colonne
         JSpinner spinnerLigne = new JSpinner(new SpinnerNumberModel(0, 0, 9, 1));
         spinnerLigne.setPreferredSize(new Dimension(50,20));
         spinnerLigne.setMinimumSize(spinnerLigne.getPreferredSize());
         spinnerLigne.setMaximumSize(spinnerLigne.getPreferredSize());
         JSpinner spinnerColonne = new JSpinner(new SpinnerNumberModel(0, 0, 9, 1));
         spinnerColonne.setPreferredSize(new Dimension(50,20));
         spinnerColonne.setMinimumSize(spinnerColonne.getPreferredSize());
         spinnerColonne.setMaximumSize(spinnerColonne.getPreferredSize());
 
         // 3. ComboBox orientation
         String[] orientations = {"Horizontal", "Vertical"};
         JComboBox<String> comboOrientation = new JComboBox<>(orientations);
 
         // 4. Panneau combiné
         JPanel panel = new JPanel(new GridLayout(0, 1));
         panel.add(new JLabel("Ligne :"));
         panel.add(spinnerLigne);
         panel.add(new JLabel("Colonne :"));
         panel.add(spinnerColonne);
         panel.add(new JLabel("Orientation :"));
         panel.add(comboOrientation);
 
         // 5. Affichage du JOptionPane
         int result = JOptionPane.showConfirmDialog(
             null,
             panel,
             "Placement du bateau",
             JOptionPane.YES_NO_OPTION,
             JOptionPane.PLAIN_MESSAGE
         );
 
         // 6. Résultat
         if (result == JOptionPane.YES_OPTION) {
              ligne = (Integer) spinnerLigne.getValue();
              colonne = (Integer) spinnerColonne.getValue();
              horizontal = comboOrientation.getSelectedItem().equals("Horizontal");
 
             System.out.println("Placement validé !");
             System.out.println("Position : (" + ligne + ", " + colonne + ")");
             System.out.println("Orientation : " + (horizontal ? "Horizontal" : "Vertical"));
             if(orchestrateur.getPartie().getJoueur1().placerBateau(taille, new Position(ligne, colonne), horizontal)){
                panelApp.ajouterNbPlace(1);
            };

         } else {
            if(result == JOptionPane.NO_OPTION){
            System.out.println("Placement annulé !");
             JOptionPane.showMessageDialog(
                null,
                "Veuillez saisir un bon emplacement!",
                "Erreur de placement",
                JOptionPane.ERROR_MESSAGE
            );
            }
             
         }
    }
}
