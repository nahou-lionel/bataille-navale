package model;

import java.util.*;

/**
 * Classe représentant un joueur contrôlé par une intelligence artificielle simple.
 * Le joueur tire de manière aléatoire en mode "chasse" et de manière ciblée en mode "cible".
 */
public class JoueurAleatoire extends Joueur {

    /**
     * Mode "chasse" : le joueur tire de manière aléatoire.
     */
    private final int CHASSE = 0;

    /**
     * Mode "cible" : le joueur tire de manière ciblée autour d'une position touchée.
     */
    private final int CIBLE = 1;

    /**
     * Mode actuel du joueur (CHASSE ou CIBLE).
     */
    private int mode = CHASSE;

    /**
     * File des positions à cibler en mode "cible".
     */
    private Queue<Position> cibles = new LinkedList<>();

    /**
     * Constructeur de la classe JoueurAleatoire.
     *
     * @param nom Le nom du joueur.
     * @param mer La mer associée au joueur.
     */
    public JoueurAleatoire(String nom, Mer mer) {
        super(nom, mer);
    }

    /**
     * Change le mode du joueur en fonction de l'état du dernier tir.
     * Passe en mode "cible" si le dernier tir a touché un bateau,
     * ou revient en mode "chasse" si la file des cibles est vide.
     */
    private void changerMode() {
        if (mode == CHASSE) {
            if (historiqueTirs.size() > 0) {
                if (historiqueTirs.get(historiqueTirs.size() - 1).getATouche()) {
                    mode = CIBLE;
                }
            }
        } else if (mode == CIBLE) {
            if (cibles.isEmpty()) {
                mode = CHASSE;
            }
        }
    }

    /**
     * Choisit une position pour tirer en fonction du mode actuel.
     * En mode "chasse", une position aléatoire est choisie.
     * En mode "cible", une position adjacente à un tir réussi est choisie.
     *
     * @return La position choisie pour tirer.
     */
    @Override
    public Position choisirPosTir() {
        changerMode();

        Position prochaineCible = null;

        if (mode == CHASSE) {
            // On choisit une position aléatoire
            Random rand = new Random();
            int l = rand.nextInt(10);
            int c = rand.nextInt(10);
            prochaineCible = new Position(l, c);
            boolean parite = (l + c) % 2 == 0;
            while (getTirsEffectues()[l][c] != null || parite) { // On ne tire pas sur les cases paires
                l = rand.nextInt(10);
                c = rand.nextInt(10);
                parite = (l + c) % 2 == 0;
                prochaineCible = new Position(l, c);
            }
        } else if (mode == CIBLE) {
            Tir dernierTir = historiqueTirs.get(historiqueTirs.size() - 1);

            if (dernierTir.getATouche()) {
                // Si touché, on ajoute les adjacents s'ils n'ont pas été tirés
                Position pos = dernierTir.getPosition();
                int l = pos.getLigne();
                int c = pos.getColonne();
                ajouterCible(l - 1, c); // Haut
                ajouterCible(l + 1, c); // Bas
                ajouterCible(l, c - 1); // Gauche
                ajouterCible(l, c + 1); // Droite
            }

            prochaineCible = cibles.remove();
        }

        return prochaineCible;
    }

    /**
     * Ajoute une position à la file des cibles si elle est valide et non déjà ciblée.
     *
     * @param l La ligne de la position.
     * @param c La colonne de la position.
     */
    private void ajouterCible(int l, int c) {
        if (l >= 0 && l < 10 && c >= 0 && c < 10) {
            Position pos = new Position(l, c);
            if (getTirsEffectues()[l][c] == null && !cibles.contains(pos)) {
                cibles.add(pos);
            }
        }
    }
}