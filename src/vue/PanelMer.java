package vue;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;

import model.*;
import controller.*;

public class PanelMer extends JPanel implements EcouteurModele {
    private Mer mer ;
    private int tailleCellule = 35; 
    private boolean afficheBateau = true;
    private int marge = 20; // Marge pour les indices de lignes et colonnes
    private HashMap<Bateau, Boolean> bateauxDessines;
    private ImageIcon gifIcon;
    private ImageIcon impactIcon;
    private HashMap<Integer, BufferedImage> imagesBateaux;
    
    public PanelMer(Mer mer){
        this.mer = mer ;
        this.mer.ajouterEcouteur(this);
        int dimension  = mer.getGrilleBateau().length*tailleCellule+35; // 35 pour la marge
        bateauxDessines = new HashMap<>();
        gifIcon = new ImageIcon(getClass().getResource("/assets/fire.gif"));
        // impactIcon = new ImageIcon(getClass().getResource("/assets/impact.png"));
        impactIcon = new ImageIcon(getClass().getResource("/assets/eau.gif"));
        imagesBateaux = new HashMap<>();
        try {
            imagesBateaux.put(2, ImageIO.read(getClass().getResource("/assets/SeaWarfareSet/bat-2.png")));
            imagesBateaux.put(3, ImageIO.read(getClass().getResource("/assets/SeaWarfareSet/bat-3.png")));
            imagesBateaux.put(4, ImageIO.read(getClass().getResource("/assets/SeaWarfareSet/bat-4.png")));
            imagesBateaux.put(5, ImageIO.read(getClass().getResource("/assets/SeaWarfareSet/bat-5.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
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
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bateauxDessines.clear();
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
                        int departX = positionX;
                        int departY = positionY;

                        if(bateauxDessines.get(b) == null){
                            drawBateau(g, b, departX, departY);
                            bateauxDessines.put(b, true);
                        }

                        // System.out.println(b);
                        // g.setColor(Color.DARK_GRAY);
                        // g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
                        // g.setColor(Color.BLACK);
                    }
                }
                if (tir != null) {
                    if (mer.getGrilleTir()[i][j].getATouche()) {
                    } else {
                        g.setColor(Color.GREEN);
                    }
                    if(tir.getATouche()){
                        g.drawImage(gifIcon.getImage(), positionX, positionY, tailleCellule, tailleCellule, this);
                    }else{
                        g.drawImage(impactIcon.getImage(), positionX, positionY, tailleCellule, tailleCellule, this);
                    }
                    g.setColor(Color.BLACK);
                    
                }
            }
        
        }
        
    }

    private  BufferedImage rotate(BufferedImage inputImage, int angle)
    {
        double rotationAngle = Math.toRadians(angle);

        int width = inputImage.getWidth();
        int height = inputImage.getHeight();
        int newWidth = (int) Math.abs(width * Math.cos(rotationAngle)) + (int) Math.abs(height * Math.sin(rotationAngle));
        int newHeight = (int) Math.abs(height * Math.cos(rotationAngle)) + (int) Math.abs(width * Math.sin(rotationAngle));

        BufferedImage outputImage = new BufferedImage(newWidth, newHeight, inputImage.getType());

        AffineTransform transform = new AffineTransform();
        transform.rotate(rotationAngle, newWidth / 2, newHeight / 2);

        transform.translate((newWidth - width) / 2, (newHeight - height) / 2);

        Graphics2D g2d = outputImage.createGraphics();
        g2d.setTransform(transform);
        g2d.drawImage(inputImage, 0, 0, null);
        g2d.dispose();

        return outputImage;
    }


    private void drawBateau(Graphics g, Bateau b, int x, int y)   {

        boolean estHorizontal = b.getOrientation();
        int l = b.getLongueur();
        BufferedImage inputImage = imagesBateaux.get(l);

        int w = tailleCellule*l;
        int h = tailleCellule;

        if (estHorizontal) {
            Image rotImage = rotate(inputImage, 90);
            g.drawImage(rotImage, x, y, w, h, null);
        } else {
            g.drawImage(inputImage, x, y, h, w, null);
        }
        
    }
}