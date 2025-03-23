package controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import vue.*;
import model.*;

/**
 * Classe MerMouseListener qui gère les événements de la souris sur le panel représentant la mer.
 * Cette classe permet de détecter les clics de l'utilisateur et d'enregistrer la position choisie.
 */
public class MerMouseListener implements MouseListener {

    /** Panel représentant la mer */
    PanelMer panelMer;

    /** Joueur humain interagissant avec la mer */
    Humain joueur;

    /**
     * Constructeur de MerMouseListener.
     *
     * @param panelMer Le panel représentant la mer.
     * @param joueur   Le joueur humain qui interagit avec la mer.
     */
    public MerMouseListener(PanelMer panelMer, Humain joueur) {
        this.panelMer = panelMer;
        this.joueur = joueur;
    }

    /**
     * Méthode appelée lorsqu'un clic de souris est détecté.
     * Si le joueur attend un clic, la position du clic est convertie en coordonnées de la grille.
     *
     * @param e L'événement de souris détecté.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        // Vérifie si le joueur attend un clic
        if (!joueur.estEnAttenteClic()) {
            return;
        }

        // Récupération des marges et de la taille des cellules
        int marge = panelMer.getMarge();
        int tailleCellule = panelMer.getTailleCellule();

        // Vérification si le clic est dans les limites de la grille
        if (e.getX() < marge || e.getX() > marge + tailleCellule * panelMer.getMer().getGrilleBateau().length
                || e.getY() < marge || e.getY() > marge + tailleCellule * panelMer.getMer().getGrilleBateau().length) {
            return;
        }

        // Calcul des coordonnées de la grille à partir des coordonnées de la souris
        int col = (e.getX() - marge) / tailleCellule;
        int li = (e.getY() - marge) / tailleCellule;

        // Enregistrement de la position choisie par le joueur
        joueur.setPositionChoisie(new Position(li, col));
    }

    /**
     * Méthode appelée lorsque le bouton de la souris est enfoncé.
     *
     * @param e L'événement de souris détecté.
     */
    @Override
    public void mousePressed(MouseEvent e) { }

    /**
     * Méthode appelée lorsque le bouton de la souris est relâché.
     *
     * @param e L'événement de souris détecté.
     */
    @Override
    public void mouseReleased(MouseEvent e) { }

    /**
     * Méthode appelée lorsque la souris entre dans le composant.
     *
     * @param e L'événement de souris détecté.
     */
    @Override
    public void mouseEntered(MouseEvent e) { }

    /**
     * Méthode appelée lorsque la souris quitte le composant.
     *
     * @param e L'événement de souris détecté.
     */
    @Override
    public void mouseExited(MouseEvent e) { }
}
