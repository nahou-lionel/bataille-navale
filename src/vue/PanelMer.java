package vue;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;

import model.*;

public class PanelMer extends JPanel implements EcouteurModele {
    private Mer mer ;
    private int tailleCellule = 50; // la taille de chaque cellule de la grille.
    private boolean afficheBateau = true;
    private int marge = 20; // ajouter une marge à notre grille pour afficher les numéros des lignes et des colonnes
    public PanelMer(Mer mer,boolean afficheBateau){
        this.mer = mer ;
        this.mer.ajouterEcouteur(this);
        this.afficheBateau = afficheBateau ;
        int dimension  = mer.getGrilleBateau().length*tailleCellule+35; // 35 dont 20 pour les marges des indices de cases et 10 en plus
        setPreferredSize(new Dimension(dimension, dimension));
    }
    
    public PanelMer(Mer mer){
        this(mer,true);
    }
    @Override
    public void modeleMisAJour(AbstractModeleEcoutable source){
        // mise à jour du panel
        repaint();
    }
     public void setAfficherBateau(boolean afficheBateau){
        this.afficheBateau = afficheBateau;
        modeleMisAJour(mer);
     }

     public Mer getMer(){
        return mer;
     }

     public int getTailleCellule(){
        return tailleCellule;
     }

     public int getMarge(){
        return marge;
     }

     public boolean getAfficherBateau(){
        return afficheBateau;
     }

     public void ajouterMouseListener(MouseListener listener){
        addMouseListener(listener);
     }
    

     public void retirerMouseListener(MouseListener listener){
        removeMouseListener(listener);
     }

     @Override
     protected void paintComponent(Graphics g){
        super.paintComponent(g);
        // Connaitre le nombre de cases, normalement c'est n*n et n est la taille de la grille
        int nbCase = mer.getGrilleBateau().length;
        int x = 30+(tailleCellule/2); //position de la largeur pour les indices de colonnes
        //Ecrire les indices des colonnes
        for(int col = 0;col<nbCase;col++){
            g.setColor(Color.BLACK);
            g.drawString(""+col,x,15); // ou mettons marge/2 pour h
            x +=tailleCellule;
        }

        //Pour dessiner les indices des lignes
        int y = 30+(tailleCellule/2);
        for(int l = 0;l<nbCase;l++){
            g.setColor(Color.BLACK);
            g.drawString(""+l,15,y);
            y += tailleCellule;
        }


        //Dessiner les cases
        //int positionX = 30;
        //int positionY = 30;

        for(int i =0;i<nbCase;i++){
            int positionY = 30+(tailleCellule*i);
            for(int j = 0;j<nbCase;j++){
                int positionX = 30+(tailleCellule*j);
                //Récupérer ce qui il est présent à la position i,j dans la grille de bateau et de tir
                Bateau b = mer.getGrilleBateau()[i][j];
                Tir tir = mer.getGrilleTir()[i][j];
                //Vérifier si il y a un bateau et je devais l'afficher, donc b est null signifie qu'il n'y a pas de bateau
                if(b!=null&&afficheBateau==true){
                    //Il y a un bateau donc on doit voir si il est coulé
                    if(b.getEstCoule()){ // la bateau a coulé je l'affiche en rouge
                        g.setColor(Color.RED);
                        g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
                    }
                    else{
                        //Le bateau n'est pas coulé 
                            g.setColor(Color.GREEN);
                            g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
                            //Dessiner si il a des tirs sur le bateau
                            if(tir!=null){
                                //Si il y a un tir dessiner le tir
                                if(tir.getATouche()){
                                    g.setColor(Color.RED);
                                    g.fillOval(positionX + (tailleCellule/3), positionY+ (tailleCellule/3), 20, 20);
                                }
                               
                            }
                      
                    }

                }
               else{
                    if(b==null ||b.getEstCoule()==false){
                        //Il n'y a pas de bateau ou qu'il n'a pas coulé donc je dessine une case vide
                        g.setColor(Color.BLACK);
                        g.drawRect(positionX, positionY, tailleCellule, tailleCellule);
                        if(tir!=null){
                            //Si il y a un tir dessiner le tir
                            if(tir.getATouche()){
                                g.setColor(Color.RED);
                                g.fillOval(positionX+ (tailleCellule/3) , positionY+ (tailleCellule/3), 20, 20);
                            }
                            else{
                                g.setColor(Color.GREEN);
                                g.fillOval(positionX+ (tailleCellule/3) , positionY+ (tailleCellule/3), 20, 20);
                            }
                        }
                        
                    }
                    else{
                        //Il y a un bateau qui a coulé
                            g.setColor(Color.RED);
                            g.fillRect(positionX, positionY, tailleCellule, tailleCellule);


                    }
               }
               //Dans tous les autres cas je fais les cases
               g.setColor(Color.BLACK);
               g.drawRect(positionX, positionY, tailleCellule, tailleCellule);
               modeleMisAJour(mer);
            }
        
        }
        
     }
}
