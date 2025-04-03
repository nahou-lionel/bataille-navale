package model;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Classe représentant la mer dans le jeu.
 * Elle contient les grilles de bateaux et de tirs, et gère le placement des bateaux ainsi que l'exécution des tirs.
 */
public class Mer extends AbstractModeleEcoutable {

    /** Grille contenant les bateaux. Chaque case peut contenir un bateau ou être vide. */
    private Bateau[][] grilleBateau;

    /** Grille contenant les tirs. Chaque case peut contenir un tir ou être vide. */
    private Tir[][] grilleTir;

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

    public void vider(){
        for (int i = 0; i < grilleBateau.length; i++) {
            for (int j = 0; j < grilleBateau[i].length; j++) {
                grilleBateau[i][j] = null;
                grilleTir[i][j] = null;
            }
        }
    }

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
     * Méthode permettant de vérifier si un bateau peut être placé à une position donnée,
     * et de le placer si possible.
     * 
     * @param b Le bateau à placer.
     * @return true si le bateau a pu être placé, false sinon.
     */
    public boolean placerBateau(Bateau b) {
        boolean estHorizontal = b.getOrientation();
        int longueur = b.getLongueur();
        int l0 = b.getP().getLigne();
        int c0 = b.getP().getColonne();

        int deltaLigne = 0;
        int deltaColonne = 0;
        if(estHorizontal){
            deltaColonne = 1;
        } else {
            deltaLigne = 1;
        }

        for (int i = 0; i < longueur; i++) {
            int l = l0 + i * deltaLigne;
            int c = c0 + i * deltaColonne;

            // Vérifier si la ligne et la colonne sont dans la grille
            if (l < 0 || l >= grilleBateau.length || c < 0 || c >= grilleBateau[0].length) {
                return false;
            }
            // Vérifier si le bateau ne deborde pas de la grille
            if(l0 + longueur * deltaLigne >= grilleBateau.length || c0 + longueur * deltaColonne >= grilleBateau[0].length){
                return false;
            }
            
            if (grilleBateau[l][c] != null) {
                return false; // Si une case est déjà occupée, le placement échoue
            }else{
                grilleBateau[l][c] = b; // Sinon, on place le bateau
            }

        }
        notifier();
        return true;
    }

    /**
     * Méthode permettant de vérifier si un tir peut être effectué à une position donnée,
     * et d'exécuter le tir si possible.
     * 
     * @param p La ligne où effectuer le tir.
     * @return true si le tir a été effectué avec succès, false si la case a déjà été tirée.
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
                if (grilleBateau[l][c].getEstCoule()) {
                    
                    nouveauTir.setACoule(true); // Si le bateau est coulé, le tir est un succès
                }   
            }
            grilleTir[l][c] = nouveauTir; // Enregistrement du tir dans la grille
            notifier();
            return nouveauTir;
        }
    }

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
            // Ajouter un espace supplémentaire pour les indices < 10 afin d'aligner
            res += (i < 10 ? i + "  " : i + " ");
            
            for (int j = 0; j < nbColonnes; j++) {
                if (grilleBateau[i][j] != null) { // si on a un bateau
                    if (montrerBateau) {
                        if (grilleTir[i][j] != null) { // si on a tiré
                            res += (grilleTir[i][j].getATouche() ? "X " : "! ");
                        } else {
                            res += "B ";
                        }
                    } else {
                        if (grilleTir[i][j] != null) { // si on a tiré
                            res += (grilleTir[i][j].getATouche() ? "X " : "! ");
                        } else {
                            res += ". ";
                        }
                    }
                } else {
                    if (grilleTir[i][j] != null) {
                        res += "! ";
                    } else {
                        res += ". ";
                    }
                }
            }
            res += "\n";
        }
        System.out.println(res);
    }
    
    @Override
    public void ajouterEcouteur(EcouteurModele e){
        ecouteurs.add(e);
    }
    @Override
    public void retirerEcouteur(EcouteurModele e){
        ecouteurs.remove(e);
    }
    @Override
    public void notifier(){
        for (EcouteurModele e : ecouteurs){
            e.modeleMisAJour(this);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(grilleBateau, grilleTir);
    }
}
