package model;

/**
 * La classe Position représente la dimension d'une grille de jeu,
 * définie par le nombre de ligne et le nombre de colonne.
 */
public class Position {
    
    private int ligne;
    private int colonne;

    /**
     * Constructeur de la classe Position.
     *
     * @param ligne    La ligne
     * @param colonne  La colonne
     */
    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    /**
     * Retourne le nombre de ligne.
     *
     * @return La valeur de ligne.
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne le nombre de colonne.
     *
     * @return La valeur de colonne.
     */
    public int getColonne() {
        return colonne;
    }

    @Override
    public String toString() {
        return "Position(" + ligne + ", " + colonne + ")";
    }
}

