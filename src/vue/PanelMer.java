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

/**
 * Classe représentant un panneau graphique pour afficher la mer dans le jeu.
 * Ce panneau gère l'affichage des bateaux, des tirs, et des animations associées.
 */
public class PanelMer extends JPanel implements EcouteurModele {
    /**
     * La mer associée à ce panneau.
     */
    private Mer mer;

    /**
     * Taille d'une cellule dans la grille (en pixels).
     */
    private int tailleCellule = 35;

    /**
     * Indique si les bateaux doivent être affichés.
     */
    private boolean afficheBateau = true;

    /**
     * Marge pour les indices de lignes et colonnes.
     */
    private int marge = 20;

    /**
     * HashMap pour suivre les bateaux déjà dessinés.
     */
    private HashMap<Bateau, Boolean> bateauxDessines;

    /**
     * Icône GIF pour les animations de tir réussi.
     */
    private ImageIcon gifIcon;

    /**
     * Icône pour les impacts de tir raté.
     */
    private ImageIcon impactIcon;

    /**
     * HashMap contenant les images des bateaux en fonction de leur longueur.
     */
    private HashMap<Integer, BufferedImage> imagesBateaux;

    /**
     * Couleur de fond du panneau.
     */
    private Color color = new Color(13, 30, 44);

    /**
     * Couleur des lignes de la grille.
     */
    private Color color2 = new Color(132, 195, 254, 255);

    /**
     * Couleur des cellules de la grille.
     */
    private Color color3 = new Color(16, 35, 57);

    /**
     * Constructeur de la classe PanelMer.
     * Initialise le panneau avec la mer associée.
     *
     * @param mer La mer à afficher dans ce panneau.
     */
    public PanelMer(Mer mer) {
        this.mer = mer;
        this.mer.ajouterEcouteur(this);
        int dimension = mer.getGrilleBateau().length * tailleCellule + 35; // 35 pour la marge
        bateauxDessines = new HashMap<>();
        gifIcon = new ImageIcon(getClass().getResource("/assets/fire.gif"));
        impactIcon = new ImageIcon(getClass().getResource("/assets/impact.png"));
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
        setBackground(color);
    }

    /**
     * Constructeur de la classe PanelMer avec une option pour afficher ou non les bateaux.
     *
     * @param mer            La mer à afficher dans ce panneau.
     * @param afficheBateau  true pour afficher les bateaux, false sinon.
     */
    public PanelMer(Mer mer, boolean afficheBateau) {
        this(mer);
        this.afficheBateau = afficheBateau;
    }

    /**
     * Méthode appelée lorsque le modèle (mer) est mis à jour.
     * Redessine le panneau.
     *
     * @param source La source du modèle mis à jour.
     */
    @Override
    public void modeleMisAJour(AbstractModeleEcoutable source) {
        if (source == this.mer) {
            revalidate();
            repaint();
        }
    }

    /**
     * Définit si les bateaux doivent être affichés ou non.
     *
     * @param afficheBateau true pour afficher les bateaux, false sinon.
     */
    public void setAfficherBateau(boolean afficheBateau) {
        this.afficheBateau = afficheBateau;
        modeleMisAJour(this.mer);
    }

    /**
     * Retourne la mer associée à ce panneau.
     *
     * @return La mer associée.
     */
    public Mer getMer() {
        return this.mer;
    }

    /**
     * Retourne la taille d'une cellule dans la grille.
     *
     * @return La taille d'une cellule (en pixels).
     */
    public int getTailleCellule() {
        return this.tailleCellule;
    }

    /**
     * Retourne la marge utilisée pour les indices de lignes et colonnes.
     *
     * @return La marge (en pixels).
     */
    public int getMarge() {
        return this.marge;
    }

    /**
     * Indique si les bateaux sont affichés.
     *
     * @return true si les bateaux sont affichés, false sinon.
     */
    public boolean getAfficherBateau() {
        return this.afficheBateau;
    }

    /**
     * Ajoute un écouteur de souris au panneau.
     *
     * @param listener L'écouteur de souris à ajouter.
     */
    public void ajouterMouseListener(MerMouseListener listener) {
        addMouseListener(listener);
    }

    /**
     * Retire un écouteur de souris du panneau.
     *
     * @param listener L'écouteur de souris à retirer.
     */
    public void retirerMouseListener(MerMouseListener listener) {
        removeMouseListener(listener);
    }

    /**
     * Redessine le panneau en affichant la grille, les bateaux, et les tirs.
     *
     * @param g L'objet Graphics utilisé pour dessiner.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        bateauxDessines.clear();
        int nbCase = mer.getGrilleBateau().length;
        g.setColor(color2);

        // Dessin des indices de lignes
        int x = marge + (tailleCellule / 2);
        for (int l = 0; l < nbCase; l++) {
            g.drawString("" + l, marge / 2, x);
            x += tailleCellule;
        }

        // Dessin des indices de colonnes
        int y = marge + (tailleCellule / 2);
        for (int col = 0; col < nbCase; col++) {
            char lettre = (char) ('A' + col);
            g.drawString(String.valueOf(lettre), y, marge / 2);
            y += tailleCellule;
        }

        // Dessin de la grille et des tirs
        for (int i = 0; i < nbCase; i++) {
            int positionY = marge + (tailleCellule * i);
            for (int j = 0; j < nbCase; j++) {
                int positionX = marge + (tailleCellule * j);

                g.setColor(color3);
                g.fillRect(positionX, positionY, tailleCellule, tailleCellule);
                g.setColor(new Color(36, 65, 91));
                g.drawRect(positionX, positionY, tailleCellule, tailleCellule);

                Tir tir = mer.getGrilleTir()[i][j];
                if (tir != null && !tir.getATouche()) {
                    g.drawImage(impactIcon.getImage(), positionX, positionY, tailleCellule, tailleCellule, this);
                }
            }
        }

        // Dessin des bateaux
        for (int i = 0; i < nbCase; i++) {
            for (int j = 0; j < nbCase; j++) {
                Bateau b = mer.getGrilleBateau()[i][j];
                if (b != null && (afficheBateau || b.getEstCoule())) {
                    if (!bateauxDessines.containsKey(b)) {
                        int posX = marge + (tailleCellule * j);
                        int posY = marge + (tailleCellule * i);
                        drawBateau(g, b, posX, posY);
                        bateauxDessines.put(b, true);
                    }
                }
            }
        }

        // Dessin des tirs réussis
        for (int i = 0; i < nbCase; i++) {
            for (int j = 0; j < nbCase; j++) {
                Tir tir = mer.getGrilleTir()[i][j];
                if (tir != null && tir.getATouche()) {
                    int posX = marge + (tailleCellule * j);
                    int posY = marge + (tailleCellule * i);
                    g.drawImage(gifIcon.getImage(), posX, posY, tailleCellule, tailleCellule, this);
                }
            }
        }
    }

    /**
     * Effectue une rotation d'une image.
     *
     * @param inputImage L'image à faire pivoter.
     * @param angle      L'angle de rotation (en degrés).
     * @return L'image pivotée.
     */
    private BufferedImage rotate(BufferedImage inputImage, int angle) {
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

    /**
     * Dessine un bateau sur le panneau.
     *
     * @param g  L'objet Graphics utilisé pour dessiner.
     * @param b  Le bateau à dessiner.
     * @param x  La position X du bateau.
     * @param y  La position Y du bateau.
     */
    private void drawBateau(Graphics g, Bateau b, int x, int y) {
        boolean estHorizontal = b.getOrientation();
        int l = b.getLongueur();
        BufferedImage inputImage = imagesBateaux.get(l);

        int w = tailleCellule * l;
        int h = tailleCellule;

        if (estHorizontal) {
            Image rotImage = rotate(inputImage, 90);
            g.drawImage(rotImage, x, y, w, h, null);
        } else {
            g.drawImage(inputImage, x, y, h, w, null);
        }
    }
}