package model;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Classe représentant la mer dans le jeu.
 * Elle contient les grilles de bateaux et de tirs, et gère le placement des bateaux ainsi que l'exécution des tirs.
 */
public class Mer extends AbstractModeleEcoutable {

    /** 
     * Grille contenant les bateaux. Chaque case peut contenir un bateau ou être vide. 
     */
    private Bateau[][] grilleBateau;

    /** 
     * Grille contenant les tirs. Chaque case peut contenir un tir ou être vide. 
     */
    private Tir[][] grilleTir;

    /**
     * Taille de la grille (taille x taille).
     */
    private int taille;

    /**
     * Constructeur de la classe Mer.
     * Initialise les grilles de bateaux et de tirs avec la taille donnée.
     * 
     * @param taille La taille des grilles (taille x taille).
     */
    public Mer(int taille) {
        this.taille = taille;
        this.grilleBateau = new Bateau[taille][taille];
        this.grilleTir = new Tir[taille][taille];
        this.ecouteurs = new ArrayList<>();
    }

    /**
     * Vide les grilles de bateaux et de tirs.
     */
    public void vider() {
        for (int i = 0; i < grilleBateau.length; i++) {
            for (int j = 0; j < grilleBateau[i].length; j++) {
                grilleBateau[i][j] = null;
                grilleTir[i][j] = null;
            }
        }
    }

    /**
     * Retire un bateau de la grille.
     * 
     * @param b Le bateau à retirer.
     */
    public void retirerBateau(Bateau b) {
        for (int i = 0; i < grilleBateau.length; i++) {
            for (int j = 0; j < grilleBateau[i].length; j++) {
                if (grilleBateau[i][j] == b) {
                    grilleBateau[i][j] = null;
                }
            }
        }
        notifier();
    }

    /**
     * Retourne la taille de la grille.
     * 
     * @return La taille de la grille.
     */
    public int getTaille() {
        return taille;
    }

    /**
     * Retourne la grille des bateaux.
     * 
     * @return La grille des bateaux.
     */
    public Bateau[][] getGrilleBateau() {
        return grilleBateau;
    }

    /**
     * Retourne la grille des tirs.
     * 
     * @return La grille des tirs.
     */
    public Tir[][] getGrilleTir() {
        return grilleTir;
    }

    /**
     * Vérifie si un bateau peut être placé à une position donnée et le place si possible.
     * 
     * @param b Le bateau à placer.
     * @return true si le bateau a pu être placé, false sinon.
     */
    public boolean placerBateau(Bateau b) {
        boolean estHorizontal = b.getOrientation();
        int longueur = b.getLongueur();
        int l0 = b.getP().getLigne();
        int c0 = b.getP().getColonne();

        int deltaLigne = estHorizontal ? 0 : 1;
        int deltaColonne = estHorizontal ? 1 : 0;

        // Vérifier si le bateau peut être placé (toutes les cases doivent être libres)
        for (int i = 0; i < longueur; i++) {
            int l = l0 + i * deltaLigne;
            int c = c0 + i * deltaColonne;

            // Vérifier si la position est dans la grille
            if (l < 0 || l >= grilleBateau.length || c < 0 || c >= grilleBateau[0].length) {
                return false;
            }

            // Vérifier si la case est déjà occupée
            if (grilleBateau[l][c] != null) {
                return false;
            }
        }

        // Placer le bateau
        for (int i = 0; i < longueur; i++) {
            int l = l0 + i * deltaLigne;
            int c = c0 + i * deltaColonne;
            grilleBateau[l][c] = b;
        }

        notifier();
        return true;
    }

    /**
     * Vérifie si un tir peut être effectué à une position donnée et l'exécute si possible.
     * 
     * @param p La position où effectuer le tir.
     * @return Le tir effectué, ou null si la case a déjà été tirée ou si la position est invalide.
     */
    public Tir placertir(Position p) {
        int l = p.getLigne();
        int c = p.getColonne();

        // Vérifier si la ligne et la colonne sont dans la grille
        if (l < 0 || l >= grilleTir.length || c < 0 || c >= grilleTir[0].length) {
            return null;
        }

        if (grilleTir[l][c] != null) {
            return null; // Si la case a déjà été tirée, le tir échoue
        } else {
            Tir nouveauTir = new Tir(p); // Création du tir
            if (grilleBateau[l][c] != null) {
                nouveauTir.setAtouche(true); // Si un bateau est touché, le tir est réussi
                grilleBateau[l][c].toucher();
            }
            grilleTir[l][c] = nouveauTir; // Enregistrement du tir dans la grille
            notifier();
            return nouveauTir;
        }
    }

    /**
     * Affiche la grille de la mer.
     * 
     * @param montrerBateau true pour afficher les bateaux, false pour ne pas les afficher.
     */
    public void afficherMer(boolean montrerBateau) {
        int nbLignes = grilleBateau.length;
        int nbColonnes = grilleBateau[0].length;

        // En-tête avec les numéros de colonnes
        String res = "   ";
        for (int j = 0; j < nbColonnes; j++) {
            res += j + " ";
        }
        res += "\n";

        // Contenu de la grille
        for (int i = 0; i < nbLignes; i++) {
            res += (i < 10 ? i + "  " : i + " ");
            for (int j = 0; j < nbColonnes; j++) {
                if (grilleBateau[i][j] != null) {
                    if (montrerBateau) {
                        res += (grilleTir[i][j] != null && grilleTir[i][j].getATouche() ? "X " : "B ");
                    } else {
                        res += (grilleTir[i][j] != null && grilleTir[i][j].getATouche() ? "X " : ". ");
                    }
                } else {
                    res += (grilleTir[i][j] != null ? "! " : ". ");
                }
            }
            res += "\n";
        }
        System.out.println(res);
    }

    /**
     * Ajoute un écouteur au modèle.
     * 
     * @param e L'écouteur à ajouter.
     */
    @Override
    public void ajouterEcouteur(EcouteurModele e) {
        ecouteurs.add(e);
    }

    /**
     * Retire un écouteur du modèle.
     * 
     * @param e L'écouteur à retirer.
     */
    @Override
    public void retirerEcouteur(EcouteurModele e) {
        ecouteurs.remove(e);
    }

    /**
     * Notifie tous les écouteurs que le modèle a été mis à jour.
     */
    @Override
    public void notifier() {
        for (EcouteurModele e : ecouteurs) {
            e.modeleMisAJour(this);
        }
    }

    /**
     * Retourne le hash code de l'objet Mer.
     * 
     * @return Le hash code basé sur les grilles de bateaux et de tirs.
     */
    @Override
    public int hashCode() {
        return Objects.hash(grilleBateau, grilleTir);
    }
}