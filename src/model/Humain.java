package model;

/**
 * Classe représentant un joueur humain dans le jeu.
 * Le joueur choisit une position pour tirer via une interaction utilisateur (par exemple, un clic).
 */
public class Humain extends Joueur {
    /**
     * La position choisie par le joueur via une interaction utilisateur.
     */
    private Position positionChoisie;

    /**
     * Constructeur de la classe Humain.
     *
     * @param nom Le nom du joueur.
     * @param mer La grille de jeu associée au joueur.
     */
    public Humain(String nom, Mer mer) {
        super(nom, mer);
    }

    /**
     * Définit la position choisie par le joueur.
     * Cette méthode est appelée par un écouteur (par exemple, un MerMouseListener) lorsqu'un clic est détecté.
     *
     * @param pos La position choisie par le joueur.
     */
    public void setPositionChoisie(Position pos) {
        this.positionChoisie = pos;
    }

    /**
     * Permet au joueur de choisir une position pour tirer.
     * Cette méthode attend qu'une position soit définie via une interaction utilisateur.
     *
     * @return La position choisie pour tirer.
     */
    @Override
    public Position choisirPosTir() {
        synchronized (this) {
            this.positionChoisie = null;

            try {
                // Attendre qu'une position soit choisie
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
            return this.positionChoisie;
        }
    }
}