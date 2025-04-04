package model;

/**
 * Classe représentant un tir dans le jeu.
 */
public class Tir {
    /** 
     * Indique si le tir a touché une cible. 
     */
    private boolean aTouche;

    /** 
     * Position du tir sur le plateau de jeu. 
     */
    private Position position;


    /**
     * Constructeur de la classe Tir.
     * Initialise l'état du tir à "non touché".
     * 
     * @param p La position du tir.
     */
    public Tir(Position p) {
        this.aTouche = false;
        this.position = p;
    }

    /**
     * Vérifie si le tir a touché une cible.
     * 
     * @return true si le tir a touché, false sinon.
     */
    public boolean getATouche() {
        return this.aTouche;
    }

    /**
     * Retourne la position du tir.
     * 
     * @return La position du tir.
     */
    public Position getPosition() {
        return this.position;
    }


    /**
     * Modifie l'état du tir pour indiquer s'il a touché une cible.
     * 
     * @param b true si le tir a touché une cible, false sinon.
     */
    public void setAtouche(boolean b) {
        this.aTouche = b;
    }

    /**
     * Retourne une représentation textuelle du tir.
     * 
     * @return Une chaîne de caractères représentant le tir.
     */
    @Override
    public String toString() {
        return "Tir : " + this.position + " a touche : " + this.aTouche ;
    }
}