package vue;

import java.awt.*;

import javax.swing.JPanel;

import model.*;

public class PanelProba extends JPanel implements EcouteurModele {
    
    private JoueurAleatoire joueur;
    private int tailleCellule = 25;
    int marge = 20;
    

    public PanelProba(JoueurAleatoire joueur){
        super();
        this.joueur = joueur;

        this.joueur.ajouterEcouteur(this);
        int dimension  = joueur.getGrilleProba().length*tailleCellule+35; // 35 pour la marge
        setPreferredSize(new Dimension(dimension, dimension));
    }

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    double[][] grilleProba = joueur.getGrilleProba();
    int nbCase = grilleProba.length;

    // Trouver la valeur absolue maximale pour normaliser
    double maxValeurAbsolue = 0;
    for (int i = 0; i < nbCase; i++) {
        for (int j = 0; j < nbCase; j++) {
            maxValeurAbsolue = Math.max(maxValeurAbsolue, Math.abs(grilleProba[i][j]));
        }
    }

    // Dessiner la grille
    for (int i = 0; i < nbCase; i++) {
        int positionY = marge + (tailleCellule * i);
        for (int j = 0; j < nbCase; j++) {
            int positionX = marge + (tailleCellule * j);

            if (grilleProba[i][j] == 0) {
                g.setColor(Color.WHITE);
            } else {
                double valeurNormalisee = Math.abs(grilleProba[i][j]) / maxValeurAbsolue;
                
                // ✅ Fix : Clamper la valeur pour éviter les erreurs
                int nuanceGris = Math.max(0, Math.min(255, (int) (255 * (1 - valeurNormalisee))));

                g.setColor(new Color(nuanceGris, nuanceGris, nuanceGris));
            }

            g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
            g.setColor(Color.BLACK);
            g.drawRect(positionX, positionY, tailleCellule, tailleCellule);
        }
    }
}

    
    @Override
    public void modeleMisAJour(AbstractModeleEcoutable source) {
        if (source == this.joueur) {
            revalidate();
            repaint();
        }
    }
}
