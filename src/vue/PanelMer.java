package vue;

import javax.swing.*;
import java.awt.*;
import model.*;
import controller.*;

public class PanelMer extends JPanel implements EcouteurModele {
    private Mer mer ;
    private int tailleCellule = 25; 
    private boolean afficheBateau = true;
    private int marge = 20; // Marge pour les indices de lignes et colonnes
    
    
    public PanelMer(Mer mer){
        this.mer = mer ;
        this.mer.ajouterEcouteur(this);
        int dimension  = mer.getGrilleBateau().length*tailleCellule+35; // 35 pour la marge
        setPreferredSize(new Dimension(dimension, dimension));
    }

    public PanelMer(Mer mer,boolean afficheBateau){
        this(mer);
        this.afficheBateau = afficheBateau;
    }

    @Override
    public void modeleMisAJour(AbstractModeleEcoutable source){
        if (source == this.mer) {
            revalidate();
            repaint();
        }
    }
    public void setAfficherBateau(boolean afficheBateau){
        this.afficheBateau = afficheBateau;
        modeleMisAJour(this.mer);
    }

    public Mer getMer(){
        return this.mer;
    }

    public int getTailleCellule(){
        return this.tailleCellule;
    }

    public int getMarge(){
        return this.marge;
    }

    public boolean getAfficherBateau(){
        return this.afficheBateau;
    }

    public void ajouterMouseListener(MerMouseListener listener){
        addMouseListener(listener);
    }


    public void retirerMouseListener(MerMouseListener listener){
        removeMouseListener(listener);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        int nbCase = mer.getGrilleBateau().length;
        int x = marge+(tailleCellule/2);

        // Dessiner les indices de colonnes (en haut)
        for(int col = 0;col<nbCase;col++){
            g.drawString(""+col,x,marge/2);
            x +=tailleCellule;
        }

        // Dessiner les indices de lignes (à gauche)
        int y = marge+(tailleCellule/2);
        for(int l = 0;l<nbCase;l++){
            g.drawString(""+l,marge/2,y);
            y += tailleCellule;
        }

        // Dessiner la grille
        for(int i =0;i<nbCase;i++){
            int positionY = marge+(tailleCellule*i);
            for(int j = 0;j<nbCase;j++){
                Bateau b = mer.getGrilleBateau()[i][j];
                Tir tir = mer.getGrilleTir()[i][j];

                int positionX = marge+(tailleCellule*j);
                
                g.drawRect(positionX, positionY, tailleCellule, tailleCellule);

                // Dessiner les bateaux si présents
                if (b != null) {
                    if (afficheBateau || ! afficheBateau && b.getEstCoule()) {
                        g.setColor(Color.DARK_GRAY);
                        g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
                        g.setColor(Color.BLACK);
                    }
                }
                if (tir != null) {
                    if (mer.getGrilleTir()[i][j].getATouche()) {
                        g.setColor(Color.RED);
                    } else {
                        g.setColor(Color.GREEN);
                    }
                    int d = tailleCellule / 2;
                    g.fillOval( positionX + d/2 , positionY + d/2, d, d);
                    g.setColor(Color.BLACK);
                    
                }
            }
        
        }
        
    }
}