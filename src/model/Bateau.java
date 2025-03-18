package model;

/**
 * Classe représentant un bateau dans le jeu.
 * Un bateau possède une orientation, une longueur, une position initiale, et un nombre de touches subies.
 */
public class Bateau {
    /** Orientation du bateau ('v' pour vertical, 'h' pour horizontal). */
    private char orientation;
    
    /** Longueur du bateau. */
    private int longueur;
    
    /** Position  du bateau. */
    private Position p;

    /** Nombre de fois que le bateau a été touché. */
    private int nbTouche;
    
    /** Indique si le bateau est coulé (true) ou non (false). */
    private boolean estCoule = false;

    /**
     * Constructeur de la classe Bateau.
     * 
     * @param longueur La longueur du bateau.
     * @param p  La position de départ du bateau.
     * @param orientation L'orientation du bateau ('v' pour vertical, 'h' pour horizontal).
     */
    public Bateau(int longueur,Position p, char orientation) {
        this.longueur = longueur;
        this.p = p ;
        this.orientation = orientation;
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
     * @return L'orientation du bateau ('v' pour vertical, 'h' pour horizontal).
     */
    public char getOrientation() {
        return this.orientation;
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
     * Retourne la position de la ligne initiale du bateau.
     * 
     * @return La ligne initiale du bateau.
     */
    public Position  getP() {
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
}
