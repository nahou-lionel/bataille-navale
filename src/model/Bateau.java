package model;

import java.util.Objects;

/**
 * Classe représentant un bateau dans le jeu.
 * Un bateau possède une orientation, une longueur, une position initiale, et un nombre de touches subies.
 */
public class Bateau {
    /** 
     * Orientation du bateau (true pour horizontal, false pour vertical). 
     */
    private boolean estHorizontal;
    
    /** 
     * Longueur du bateau. 
     */
    private int longueur;
    
    /** 
     * Position initiale du bateau. 
     */
    private Position p;

    /** 
     * Nombre de fois que le bateau a été touché. 
     */
    private int nbTouche;
    
    /** 
     * Indique si le bateau est coulé (true) ou non (false). 
     */
    private boolean estCoule = false;

    /**
     * Constructeur de la classe Bateau.
     * 
     * @param longueur       La longueur du bateau.
     * @param p              La position de départ du bateau.
     * @param estHorizontal  L'orientation du bateau (true pour horizontal, false pour vertical).
     */
    public Bateau(int longueur, Position p, boolean estHorizontal) {
        this.longueur = longueur;
        this.p = p;
        this.estHorizontal = estHorizontal;
        this.nbTouche = 0;
    }

    /**
     * Méthode appelée lorsqu'un tir touche le bateau.
     * Augmente le nombre de touches subies et vérifie si le bateau est coulé.
     */
    public void toucher() {
        nbTouche++;
        if (nbTouche == longueur) {
            estCoule = true;
        }
    }

    /**
     * Retourne l'orientation du bateau.
     * 
     * @return true si le bateau est horizontal, false s'il est vertical.
     */
    public boolean getOrientation() {
        return this.estHorizontal;
    }

    /**
     * Retourne la longueur du bateau.
     * 
     * @return La longueur du bateau.
     */
    public int getLongueur() {
        return this.longueur;
    }

    /**
     * Retourne la position initiale du bateau.
     * 
     * @return La position initiale du bateau.
     */
    public Position getP() {
        return this.p;
    }

    /**
     * Retourne le nombre de touches subies par le bateau.
     * 
     * @return Le nombre de touches subies.
     */
    public int nbTouche() {
        return this.nbTouche;
    }

    /**
     * Retourne l'état du bateau : s'il est coulé ou non.
     * 
     * @return true si le bateau est coulé, false sinon.
     */
    public boolean getEstCoule() {
        return this.estCoule;
    }

    /**
     * Retourne le hash code du bateau.
     * 
     * @return Le hash code basé sur les attributs du bateau.
     */
    @Override
    public int hashCode() {
        return Objects.hash(estHorizontal, longueur, p, nbTouche, estCoule);
    }

    /**
     * Retourne une représentation textuelle du bateau.
     * 
     * @return Une chaîne de caractères représentant le bateau.
     */
    @Override
    public String toString() {
        return "Bateau [estHorizontal=" + estHorizontal + ", longueur=" + longueur + ", p=" + p + ", nbTouche=" + nbTouche
                + ", estCoule=" + estCoule + "]";
    }
}