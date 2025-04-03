package vue;
import javax.swing.*;

import controller.Aleatoire;
import controller.NouvellePartie;
import controller.Placer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

import model.Orchestrateur;
public class PanelJeu extends JPanel {
    private Orchestrateur orchestrateur;
    private PanelMer panel1;
    private PanelMer panel2;
    private int compteur = 0 ;
    JLabel partieMoment;
    private JPanel panelControl;
    private JPanel panelPlaceBateau;
    private int nbPlace; //Savoir le nombre de bateaux déja placés sur la mer du Joueur
    private Color color = new Color(13, 30, 44);
    private Color color2 = new Color(132,195,254,255);
    private Color color3 = new Color(16,35,57);
    private int nbBateaux = 4;
    private JFrame frame;
    public PanelJeu(Orchestrateur orchestrateur, PanelMer panel1,PanelMer panel2,PanelProba panelProba,JFrame frame){
        this.orchestrateur = orchestrateur;
        this.panel1 = panel1;
        this.panel2 = panel2;
        this.frame = frame;
        nbPlace = 0;
        setBackground(color);
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        partieMoment = new JLabel ("PLACER VOS BATEAUX");
        partieMoment.setForeground(Color.WHITE);
        partieMoment.setFont(new Font("Arial", Font.BOLD, 28));
        partieMoment.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelControl = new JPanel();//Ce panel gardera les deux PanelMer et le PanelProba
        panelControl.setBackground(color);
        panelControl.setLayout(new FlowLayout(FlowLayout.LEFT, 150, 10));
        JPanel panelIntermediaire = new JPanel();
        panelIntermediaire.setLayout(new BoxLayout(panelIntermediaire, BoxLayout.X_AXIS));
        panelIntermediaire.setBackground(color);
        panelIntermediaire.add(Box.createHorizontalStrut(100));
        panelIntermediaire.add(panel1);
        panelIntermediaire.add(Box.createHorizontalStrut(120));
        panelIntermediaire.add(panel2);
        panelControl.add(panelIntermediaire);
        panelPlaceBateau = new JPanel();
        panelPlaceBateau.setBackground(color);
        panelPlaceBateau.setLayout(new BoxLayout(panelPlaceBateau,BoxLayout.Y_AXIS));
        panelPlaceBateau.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.add(Box.createVerticalStrut(20));
        this.add(partieMoment);
        this.add(Box.createVerticalStrut(20));
        this.add(panelControl);
        creerZoneConfigBateau();
        this.add(Box.createVerticalStrut(20));
        this.add(panelPlaceBateau);
        
    }

    //Méthode pour créer la zone qui permettra de placer les bâteaux
    private void creerZoneConfigBateau(){
        for(int i = 0;i<nbBateaux;i++){
            JPanel panel = new JPanel();
            panel.setBackground(color3);
            panel.setPreferredSize(new Dimension(700, 80));
            panel.setMaximumSize(panel.getPreferredSize());
            panel.putClientProperty("FlatLaf.style", "arc: 20");
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 15));
            panel.setAlignmentX(Component.CENTER_ALIGNMENT);
            ImageIcon image = new ImageIcon(getClass().getResource("/assets/SeaWarfareSet/bat-" + (nbBateaux - i + 1) + ".png"));
            BufferedImage bufferedImage = new BufferedImage(image.getIconWidth(), image.getIconHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = bufferedImage.createGraphics();
            g2d.drawImage(image.getImage(), 0, 0, null);
            g2d.dispose();
            BufferedImage rotated = rotate(bufferedImage, 90);
            JLabel label1 = new JLabel(new ImageIcon(rotated));
            panel.add(label1);
           JLabel label2 = new JLabel("TAILLE :"+(nbBateaux-i+1));
           label2.setFont(new Font("Arial", Font.BOLD, 14));
           label2.setForeground(Color.WHITE);
            panel.add(label2);
            JLabel cellule = new JLabel("CELLULE");
            cellule.setFont(new Font("Arial", Font.BOLD, 14));
            cellule.setForeground(Color.WHITE);
            panel.add(cellule);
            JTextField entrer = new JTextField();
          entrer.putClientProperty("JTextField.placeholderText", "??");
          entrer.setBackground(color2);
          entrer.setForeground(Color.WHITE);
          entrer.setPreferredSize(new Dimension(40,30));
          entrer.setMinimumSize(entrer.getPreferredSize());
         entrer.setFont(new Font("Arial", Font.BOLD, 14));
          entrer.setMaximumSize(entrer.getPreferredSize());
          panel.add(entrer);
            String[] orientations = {"H", "V"};
          JComboBox<String> comboOrientation = new JComboBox<>(orientations);
          comboOrientation.setPreferredSize(new Dimension(50,25));
          comboOrientation.setMinimumSize(comboOrientation.getPreferredSize());
          comboOrientation.setMaximumSize(comboOrientation.getPreferredSize());
          comboOrientation.setBackground(color3);
          comboOrientation.setForeground(Color.WHITE);
          panel.add(comboOrientation);
         
            JButton button = new  JButton("PLACER");
            button.setFont(new Font("Arial", Font.BOLD, 12));
         button.addActionListener(new Placer(orchestrateur, (nbBateaux - i+1), this,comboOrientation,entrer));
            button.setBackground(Color.ORANGE);
            button.setForeground(Color.WHITE);
            panel.add(button);
            panelPlaceBateau.add(panel);
            panelPlaceBateau.add(Box.createVerticalStrut(10));
            
        }
        //Boutton pour lancer le jeu
        JButton demarrer = new JButton("DEMARRER");
        demarrer.setBackground(Color.ORANGE);
        demarrer.setForeground(Color.WHITE);
        demarrer.setFocusPainted(getFocusTraversalKeysEnabled());
        demarrer.setFont(new Font("Arial", Font.BOLD, 12));
        demarrer.setPreferredSize(new Dimension(150,35));
        demarrer.setMinimumSize(demarrer.getPreferredSize());
        demarrer.setMaximumSize(demarrer.getPreferredSize());
        demarrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        demarrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                    demarrerPartie();
                    System.out.println(orchestrateur.getPartie().gagnant());
               
               
            }
        });
        JButton aleatoire = new JButton("ALEATOIRE");
        aleatoire.setBackground(color3);
        aleatoire.setForeground(Color.WHITE);
        aleatoire.setFont(new Font("Arial", Font.BOLD, 12));
        aleatoire.setPreferredSize(new Dimension(150,35));
        aleatoire.setMinimumSize(demarrer.getPreferredSize());
        aleatoire.setMaximumSize(demarrer.getPreferredSize());
        aleatoire.setAlignmentX(Component.CENTER_ALIGNMENT);
        aleatoire.addActionListener(new Aleatoire(orchestrateur, this));
        JButton nouvellePartie = new JButton("RECOMMENCER");
        nouvellePartie.setBackground(color3);
        nouvellePartie.setForeground(Color.WHITE);
        nouvellePartie.setFont(new Font("Arial", Font.BOLD, 12));
        nouvellePartie.setPreferredSize(new Dimension(150,35));
        nouvellePartie.setMinimumSize(demarrer.getPreferredSize());
        nouvellePartie.setMaximumSize(demarrer.getPreferredSize());
        nouvellePartie.setAlignmentX(Component.CENTER_ALIGNMENT);
        nouvellePartie.addActionListener(new NouvellePartie(orchestrateur, frame));
        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons,BoxLayout.Y_AXIS));
        buttons.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttons.setBackground(color);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(demarrer);
        buttons.add(Box.createVerticalStrut(20));
        buttons.add(aleatoire);
        buttons.add(Box.createVerticalStrut(20));
        buttons.add(nouvellePartie);
        panelControl.add(buttons);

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
        if(verifierNbPlace()&&compteur==0){
            compteur ++;
            System.out.println("On entre dans demarrer partie:"+verifierNbPlace()+"\n"+"Le gagnaaant est"+orchestrateur.getPartie().gagnant()+"\n");
            System.out.println("Partie démarrée");
            activerPlacementBateau(false);
            panelPlaceBateau.setVisible(false);
            JOptionPane.showMessageDialog(
                null,
                "Tirez sur la grille ennemie: " ,
                "Partie commencée",
                JOptionPane.INFORMATION_MESSAGE
            );
            partieMoment.setText("PARTIE EN COURS");
            panelPlaceBateau.repaint();
            panelPlaceBateau.revalidate();

           
            //la méthode jouer de l'orchestateur fait planter l'interface si les deux restent sur le même thread
             //Utilisation d'un autre thread pour y palier
            new Thread(new Runnable() {
                @Override
                public void run() {
                    orchestrateur.jouer();
                    JOptionPane.showMessageDialog(
                        null,
                        "La partie est terminée ! Gagnant : " + orchestrateur.getPartie().gagnant().getNom(),
                        "Fin de partie",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    partieMoment.setText("PARTIE TERMINEE");
                }
            }).start();

        }
       
        else{
           if((!verifierNbPlace())&&compteur==0){
            System.out.println("On entre dans demarrer partie:"+verifierNbPlace()+"\n"+"Le gagnaaant est"+orchestrateur.getPartie().gagnant()+"\n");
            JOptionPane.showMessageDialog(null,
                "Finissez de placer vos bateaux",
                "Impossible de démarrer",
                JOptionPane.ERROR_MESSAGE
            );
           }

           else{
                if(orchestrateur.getPartie().estFini()){
                    JOptionPane.showMessageDialog(null,
                    "Appuyez sur recommencer",
                    "Partie terminée",
                    JOptionPane.INFORMATION_MESSAGE
                );
                } 
           }
        }
    }

    public void demanderRecommencer(){   
        JOptionPane.showMessageDialog(null,
        "Appuyer sur recommencer",
        "Partie déja terminée",
        JOptionPane.ERROR_MESSAGE
    );
    }

    public void activerPlacementBateau(boolean active) {
        for (Component comp : panelPlaceBateau.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                for (Component innerComp : panel.getComponents()) {
                    if (innerComp instanceof JSpinner || innerComp instanceof JButton || innerComp instanceof JComboBox) {
                        innerComp.setEnabled(active);
                    }
                }
            }
        }

    }
    
    public PanelMer getPanelMer1(){
        return panel1;
    }
    public PanelMer getPanelMer2(){
        return panel2;
    }
    public JFrame getFrame(){
        return frame;
    }

    private BufferedImage rotate(BufferedImage inputImage, int angle) {
        double rotationAngle = Math.toRadians(angle);
        int width = inputImage.getWidth();
        int height = inputImage.getHeight();
        int newWidth = (int) Math.abs(width * Math.cos(rotationAngle)) + (int) Math.abs(height * Math.sin(rotationAngle));
        int newHeight = (int) Math.abs(height * Math.cos(rotationAngle)) + (int) Math.abs(width * Math.sin(rotationAngle));
        BufferedImage outputImage = new BufferedImage(newWidth, newHeight, inputImage.getType());
        AffineTransform transform = new AffineTransform();
        transform.rotate(rotationAngle, newWidth / 2.0, newHeight / 2.0);
        transform.translate((newWidth - width) / 2.0, (newHeight - height) / 2.0);
        Graphics2D g2d = outputImage.createGraphics();
        g2d.setTransform(transform);
        g2d.drawImage(inputImage, 0, 0, null);
        g2d.dispose();
        return outputImage;
    }
    
}
