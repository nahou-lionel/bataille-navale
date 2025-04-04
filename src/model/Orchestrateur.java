package model;

/**
 * Classe Orchestrateur.
 * Gère le déroulement de la partie en orchestrant les actions des joueurs.
 */
public class Orchestrateur {
    /**
     * La partie en cours.
     */
    private Partie partie;

    /**
     * Constructeur de la classe Orchestrateur.
     *
     * @param partie La partie à orchestrer.
     */
    public Orchestrateur(Partie partie) {
        this.partie = partie;
    }

    /**
     * Lance et gère le déroulement de la partie.
     * Les bateaux sont placés, puis les joueurs jouent à tour de rôle
     * jusqu'à ce qu'un gagnant soit déterminé.
     */
    public void jouer() {
        // Placement des bateaux pour le joueur 2
        this.partie.getJoueur2().placerBateauxAleatoirement(this.partie.getLongueurs());

        System.out.println(" ----- Début de la partie ----");

        // Boucle de jeu
        while (!this.partie.estFini()) {
            Position pos = null;
            boolean tirValide;

            do {
                // Le joueur courant choisit une position pour tirer
                pos = this.partie.getjoueurCourant().choisirPosTir();
                // Exécute le tir et vérifie s'il est valide
                tirValide = this.partie.executerTir(pos);
            } while (!tirValide); // Répète jusqu'à ce qu'un tir valide soit effectué
        }

        // Affiche le gagnant
        System.out.println("Le gagnant est " + this.partie.gagnant().getNom());
    }

    /**
     * Retourne la partie orchestrée.
     *
     * @return La partie en cours.
     */
    public Partie getPartie() {
        return this.partie;
    }
}