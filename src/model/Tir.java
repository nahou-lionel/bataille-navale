package model;

/**
 * Classe représentant un tir dans le jeu.
 */
public class Tir {
    /** Indique si le tir a touché une cible. */
    private boolean aTouche;

    /**
     * Constructeur de la classe Tir.
     * Initialise l'état du tir à "non touché".
     */
    public Tir() {
        this.aTouche = false;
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
     * Modifie la situation courante du tir.
     */

    public void setAtouche(boolean b){
        this.aTouche = b;
    }
}
