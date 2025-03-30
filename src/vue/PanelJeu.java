package vue;
import javax.swing.*;

import controller.Aleatoire;
import controller.Placer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Orchestrateur;
public class PanelJeu extends JPanel {
    private Orchestrateur orchestrateur;
    private PanelMer panel1;
    private PanelMer panel2;
    private PanelProba panelProba;
    private JPanel panelControl;
    private JPanel panelPlaceBateau;
    private int nbPlace; //Savoir le nombre de bateaux déja placés sur la mer du Joueur
    private Color color = new Color(10,44,63,255);
    private int nbBateaux = 6;
    private JFrame frame;
    public PanelJeu(Orchestrateur orchestrateur, PanelMer panel1,PanelMer panel2,PanelProba panelProba,JFrame frame){
        this.orchestrateur = orchestrateur;
        this.panel1 = panel1;
        this.panel2 = panel2;
        this.panelProba = panelProba;
        this.frame = frame;
        nbPlace = 0;
        setBackground(color);
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        panelControl = new JPanel();//Ce panel gardera les deux PanelMer et le PanelProba
        panelControl.setBackground(color);
        panelControl.setLayout(new FlowLayout(FlowLayout.LEFT, 50, 10));
        panelControl.add(panel1);
        panelControl.add(panel2);
        panelControl.add(panelProba);
        panelPlaceBateau = new JPanel();
        panelPlaceBateau.setBackground(color);
        panelPlaceBateau.setLayout(new BoxLayout(panelPlaceBateau,BoxLayout.Y_AXIS));
        this.add(panelControl);
        creerZoneConfigBateau();
        this.add(Box.createVerticalStrut(10));
        this.add(panelPlaceBateau);
        
    }

    //Méthode pour créer la zone qui permettra de placer les bâteaux
    private void creerZoneConfigBateau(){
        for(int i = 1;i<nbBateaux-1;i++){
            JPanel panel = new JPanel();
            panel.setBackground(Color.WHITE);
            panel.setForeground(Color.WHITE);
            panel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
            panel.setPreferredSize(new Dimension(260,35));
            panel.setMinimumSize(panel.getPreferredSize());
            panel.setMaximumSize(panel.getPreferredSize());
            panel.setAlignmentX(Component.CENTER_ALIGNMENT);
           // panel.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
           JLabel label1 = new JLabel("BATEAU "+(i));
           label1.setFont(new Font("Arial", Font.BOLD, 12));
            panel.add(label1);
           JLabel label2 = new JLabel("TAILLE :"+(nbBateaux-i));
           label2.setFont(new Font("Arial", Font.BOLD, 12));
            panel.add(label2);
            JButton button = new  JButton("PLACER");
            // button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.addActionListener(new Placer(orchestrateur, (nbBateaux-i),this));
            button.setBackground(color);
            button.setForeground(Color.WHITE);
            panel.add(button);
            panelPlaceBateau.add(panel);
            panelPlaceBateau.add(Box.createVerticalStrut(20));
            
        }
        JPanel panel3 = new JPanel();
        panel3.setBackground(Color.WHITE);
        panel3.setForeground(Color.WHITE);
        panel3.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panel3.setPreferredSize(new Dimension(260,35));
        panel3.setMinimumSize(panel3.getPreferredSize());
        panel3.setMaximumSize(panel3.getPreferredSize());
        panel3.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel label3 = new JLabel("BATEAU 5");
        label3.setFont(new Font("Arial", Font.BOLD, 12));
        panel3.add(label3);
        JLabel label4 = new JLabel("TAILLE :3");
        label4.setFont(new Font("Arial", Font.BOLD, 12));
        panel3.add(label4);
        JButton button1 = new  JButton("PLACER");
        button1.addActionListener(new Placer(orchestrateur, (3),this));
        button1.setBackground(color);
        button1.setForeground(Color.WHITE);
        button1.setFont(new Font("Arial", Font.BOLD, 12));
        panel3.add(button1);
        panelPlaceBateau.add(panel3);
        panelPlaceBateau.add(Box.createVerticalStrut(20));

        JPanel panel4 = new JPanel();
        panel4.setBackground(Color.WHITE);
        panel4.setForeground(Color.WHITE);
        panel4.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panel4.setPreferredSize(new Dimension(260,35));
        panel4.setMinimumSize(panel4.getPreferredSize());
        panel4.setMaximumSize(panel4.getPreferredSize());
        panel4.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel label6 = new JLabel("BATEAU 6");
        label6.setFont(new Font("Arial", Font.BOLD, 12));
        panel4.add(label6);
        JLabel label7 = new JLabel("TAILLE:2");
        label7.setFont(new Font("Arial", Font.BOLD, 12));
        panel4.add(label7);
        JButton button2= new  JButton("PLACER");
        button2.addActionListener(new Placer(orchestrateur, (2),this));
        button2.setFont(new Font("Arial", Font.BOLD, 12));
        button2.setBackground(color);
        button2.setForeground(Color.WHITE);
        panel4.add(button2);
        panelPlaceBateau.add(panel4);
        panelPlaceBateau.add(Box.createVerticalStrut(10));

        //Boutton pour lancer le jeu
        JButton demarrer = new JButton("DEMARRER");
        demarrer.setBackground(Color.ORANGE);
        demarrer.setForeground(Color.WHITE);
        demarrer.setFont(new Font("Arial", Font.BOLD, 12));
        demarrer.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        demarrer.setPreferredSize(new Dimension(150,35));
        demarrer.setMinimumSize(demarrer.getPreferredSize());
        demarrer.setMaximumSize(demarrer.getPreferredSize());
        demarrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        demarrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                demarrerPartie();
            }
        });
        JButton aleatoire = new JButton("ALEATOIRE");
        aleatoire.setBackground(Color.ORANGE);
        aleatoire.setForeground(Color.WHITE);
        aleatoire.setFont(new Font("Arial", Font.BOLD, 12));
        aleatoire.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        aleatoire.setPreferredSize(new Dimension(150,35));
        aleatoire.setMinimumSize(demarrer.getPreferredSize());
        aleatoire.setMaximumSize(demarrer.getPreferredSize());
        aleatoire.setAlignmentX(Component.CENTER_ALIGNMENT);
        aleatoire.addActionListener(new Aleatoire(orchestrateur, this));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT,30,10));
        buttons.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttons.setBackground(color);
        buttons.setPreferredSize(new Dimension(400,50));
        buttons.setMinimumSize(buttons.getPreferredSize());
        buttons.setMaximumSize(buttons.getPreferredSize());
        buttons.add(demarrer);
        buttons.add(aleatoire);
        panelPlaceBateau.add(Box.createVerticalStrut(10));
        panelPlaceBateau.add(buttons);

    }

    //Méthode pour mettre à jour le nombre de Bateaux déja placés
    public void ajouterNbPlace(int i){
        nbPlace+=i;
    }

    public int getNbPlace(){
        return nbPlace;
    }

    //Méthode pour vérifier si les bateaux ont tous été placé
    private boolean verifierNbPlace(){
        return nbPlace == nbBateaux;
    }

    //Méthode pour démarrer une partie
    public void  demarrerPartie(){
        if(verifierNbPlace()){
            System.out.println("Partie démarrée");
            panelPlaceBateau.removeAll();
            panelPlaceBateau.repaint();
            panelPlaceBateau.revalidate();
            JLabel labelPartie = new JLabel("PARTIE DEMARREE!!!!!!!!");
            labelPartie.setFont(new Font("Arial", Font.BOLD, 50));
            labelPartie.setAlignmentX(Component.CENTER_ALIGNMENT);
            labelPartie.setForeground(Color.WHITE);
            panelPlaceBateau.add(labelPartie);

            //Utilisation d'un thread car l'application plante sinon
            //la méthode jouer de l'orchestateur plante l'interface si les deux restent sur le même thread
            new Thread(new Runnable() {
                @Override
                public void run() {
                    orchestrateur.jouer();
                    labelPartie.setText("PARTIE TERMINEE!!!!!");
                    JOptionPane.showMessageDialog(
                        null,
                        "La partie est terminée ! Gagnant : " + orchestrateur.getPartie().gagnant().getNom(),
                        "Fin de partie",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }).start();
            
        }
       
        else{
            JOptionPane.showMessageDialog(
                null,
                "Finissez de placer vos bateaux",
                "Impossible de démarrer",
                JOptionPane.ERROR_MESSAGE
            );
            
        }
    }

    public PanelMer getPanelMer1(){
        return panel1;
    }
    public PanelMer getPanelMer2(){
        return panel2;
    }

    public PanelProba getPanelProba(){
        return panelProba;
    }

    public JFrame getFrame(){
        return frame;
    }
}
