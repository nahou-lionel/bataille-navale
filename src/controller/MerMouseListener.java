package controller;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import  vue.*;
import model.*;


public class MerMouseListener implements MouseListener {

    PanelMer panelMer;
    Humain joueur;

    public MerMouseListener(PanelMer panelMer, Humain joueur) {
        this.panelMer = panelMer;
        this.joueur = joueur;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (!joueur.estEnAttenteClic()) {
            return;
        }

        int marge = panelMer.getMarge();
        int tailleCellule = panelMer.getTailleCellule();
        if (e.getX() < marge || e.getX() > marge + tailleCellule * panelMer.getMer().getGrilleBateau().length
            || e.getY() < marge || e.getY() > marge + tailleCellule * panelMer.getMer().getGrilleBateau().length) {
            return;
        }

        int col = (e.getX() - marge) / tailleCellule;
        int li = (e.getY() - marge) / tailleCellule;



        joueur.setPositionChoisie(new Position(li, col));
    }

    @Override
    public void mousePressed(MouseEvent e) { }

    @Override
    public void mouseReleased(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }
}
