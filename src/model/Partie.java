package model;

/**
 * Classe représentant une partie du jeu.
 * Gère les joueurs, la grille, les tirs et l'état de la partie.
 */
public class Partie {
    /**
     * Le joueur courant, dont c'est le tour de jouer.
     */
    private Joueur joueurCourant;

    /**
     * Le premier joueur de la partie.
     */
    private Joueur joueur1;

    /**
     * Le second joueur de la partie.
     */
    private Joueur joueur2;

    /**
     * La taille de la grille de jeu.
     */
    private int tailleGrille;

    /**
     * Les longueurs des bateaux à placer sur la grille.
     */
    private Integer[] longueurs;

    /**
     * Constructeur de la classe Partie.
     *
     * @param joueur1      Le premier joueur.
     * @param joueur2      Le second joueur.
     * @param tailleGrille La taille de la grille de jeu.
     * @param longueurs    Les longueurs des bateaux.
     */
    public Partie(Joueur joueur1, Joueur joueur2, int tailleGrille, Integer[] longueurs) {
        this.joueurCourant = joueur1;
        this.joueur1 = joueur1;
        this.joueur2 = joueur2;
        this.tailleGrille = tailleGrille;
        this.longueurs = longueurs;
    }

    /**
     * Vérifie si un joueur a gagné la partie.
     *
     * @param j Le joueur à vérifier.
     * @return true si le joueur a gagné, false sinon.
     */
    public boolean aGagne(Joueur j) {
        Joueur jAdv = (j == joueur1) ? joueur2 : joueur1;

        for (Bateau b : jAdv.getFlotte()) {
            if (!b.getEstCoule()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retourne le joueur gagnant de la partie.
     *
     * @return Le joueur gagnant, ou null si aucun joueur n'a encore gagné.
     */
    public Joueur gagnant() {
        if (joueur1.getFlotte().isEmpty() && joueur2.getFlotte().isEmpty()) {
            return null;
        }

        if (aGagne(joueur1)) {
            return joueur1;
        }
        if (aGagne(joueur2)) {
            return joueur2;
        }

        return null;
    }

    /**
     * Vérifie si la partie est terminée.
     *
     * @return true si la partie est terminée, false sinon.
     */
    public boolean estFini() {
        return this.gagnant() != null;
    }

    /**
     * Affiche la situation actuelle de la partie pour le joueur courant.
     * Affiche la grille du joueur courant avec ses bateaux et les tirs reçus,
     * ainsi que la grille de l'adversaire avec les tirs effectués.
     */
    public void afficherSituation() {
        Mer merCourrant = this.joueurCourant.getMer();
        Mer merAdv = (this.joueurCourant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();

        System.out.println("Mer de " + this.joueurCourant.getNom());
        merCourrant.afficherMer(true);
        System.out.println("Mer de l'adversaire");
        merAdv.afficherMer(false);
    }

    /**
     * Affiche la situation actuelle de la partie pour un joueur spécifique.
     *
     * @param joueur Le joueur pour lequel afficher la situation.
     */
    public void afficherSituationPourJoueur(Joueur joueur) {
        Mer merJoueur = joueur.getMer();
        Mer merAdv = (joueur == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();

        System.out.println("Mer de " + joueur.getNom());
        merJoueur.afficherMer(true);
        System.out.println("Mer de l'adversaire");
        merAdv.afficherMer(false);
    }

    /**
     * Exécute un tir à une position donnée sur la grille de l'adversaire.
     *
     * @param pos La position du tir.
     * @return true si le tir a été exécuté avec succès, false sinon.
     */
    public boolean executerTir(Position pos) {
        if (pos == null) {
            return false;
        }
        Mer merAdv = (this.joueurCourant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();

        Tir resultaTir = this.joueurCourant.tirer(merAdv, pos);

        // On met à jour la grille de tirs effectués du joueur courant
        this.joueurCourant.getTirsEffectues()[pos.getLigne()][pos.getColonne()] = resultaTir;

        if (resultaTir != null) {
            this.joueurCourant.getHistoriqueTirs().add(resultaTir);

            // Changer de joueur courant
            this.joueurCourant = (this.joueurCourant == this.joueur1) ? this.joueur2 : this.joueur1;

            return true;
        }
        return false;
    }

    /**
     * Retourne le joueur courant.
     *
     * @return Le joueur courant.
     */
    public Joueur getjoueurCourant() {
        return joueurCourant;
    }

    /**
     * Retourne le premier joueur.
     *
     * @return Le premier joueur.
     */
    public Joueur getJoueur1() {
        return joueur1;
    }

    /**
     * Retourne le second joueur.
     *
     * @return Le second joueur.
     */
    public Joueur getJoueur2() {
        return joueur2;
    }

    /**
     * Retourne la taille de la grille de jeu.
     *
     * @return La taille de la grille.
     */
    public int getTailleGrille() {
        return tailleGrille;
    }

    /**
     * Retourne les longueurs des bateaux.
     *
     * @return Un tableau contenant les longueurs des bateaux.
     */
    public Integer[] getLongueurs() {
        return longueurs;
    }
}