package model;

/**
 * Classe représentant un tir dans le jeu.
 */
public class Tir {
    /** Indique si le tir a touché une cible. */
    private boolean aTouche;
    private Position position;
    private boolean aCoule;

    /**
     * Constructeur de la classe Tir.
     * Initialise l'état du tir à "non touché".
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

    public Position getPosition(){
        return this.position;
    }

    public boolean getACoule(){
        return this.aCoule;
    }


    /**
     * Modifie la situation courante du tir.
     */

    public void setAtouche(boolean b){
        this.aTouche = b;
    }

    public void setACoule(boolean b){
        this.aCoule = b;
    }

    @Override
    public String toString(){
        return "Tir : " + this.position + " a touche : " + this.aTouche + " a coule : " + this.aCoule;
    }
}
