package model;
import java.util.*;

/**
 * Classe représentant la mer dans le jeu.
 * Elle contient les grilles de bateaux et de tirs, et gère le placement des bateaux ainsi que l'exécution des tirs.
 */
public class Mer {
    /** Grille contenant les bateaux. Chaque case peut contenir un bateau ou être vide. */
    private Bateau[][] grilleBateau;

    /** Grille contenant les tirs. Chaque case peut contenir un tir ou être vide. */
    private Tir[][] grilleTir;

    /**
     * Constructeur de la classe Mer.
     * Initialise les grilles de bateaux et de tirs avec la taille donnée.
     * 
     * @param longueur La taille des grilles (longueur x longueur).
     */
    public Mer(int longueur) {
        this.grilleBateau = new Bateau[longueur][longueur];
        this.grilleTir = new Tir[longueur][longueur];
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
        char orientation = b.getOrientation();
        int longueur = b.getLongueur();
        int l0 = b.getP().getLigne();
        int c0 = b.getP().getColonne();
        int dx,dy;
        int tmpl0 = l0;
        int tmpc0  = c0;


        if(orientation=='v'){
            dx = 1;
            dy = 0;
        }
        else{
            dx=0;
            dy =1;
        }
        for(int i = 0; i < longueur; i++) {
                if (grilleBateau[tmpl0][tmpc0] != null) {
                    return false; // Si une case est déjà occupée, le placement échoue
                }
                tmpl0 += dx;
                tmpc0 +=dy;
        }
        for (int j = 0; j < longueur; j++) {
                grilleBateau[l0][c0] = b; // Placement du bateau
                l0 +=dx;
                c0 += dy;
            }
        return true;
    }

    /**
     * Méthode permettant de vérifier si un tir peut être effectué à une position donnée,
     * et d'exécuter le tir si possible.
     * 
     * @param p La ligne où effectuer le tir.
     * @return true si le tir a été effectué avec succès, false si la case a déjà été tirée.
     */
    public boolean placertir(Position p) {
        int l = p.getLigne();
        int c = p.getColonne();
        if (grilleTir[l][c] != null) {
            return false; // Si la case a déjà été tirée, le tir échoue
        } else {
            Tir nouveauTir = new Tir(); // Création du tir
            if(grilleBateau[l][c]!=null){
                nouveauTir.setAtouche(true);
                Bateau bateau = grilleBateau[l][c];
                bateau.toucher();
            }
            grilleTir[l][c] = nouveauTir; // Enregistrement du tir dans la grille
            return true;
        }
    }

/**
     * Méthode permettant d'afficher la mer lors de la situation actuelle
     * @param montrerBateau permet de savoir si c'est la mer du joueur actuel ou celle de l'adversaire.
     * @return l'affiichage de la mer sous forme de String 
     */
    public String afficherMer(boolean montrerBateau){
            StringBuilder str = new StringBuilder();
            str.append("  ");
            int maxIndex= grilleBateau.length-1;
            //Affichage des numéros de colonnes
            for(int i =0;i<=maxIndex;i++){
                str.append(i+" ");
            }
            str.append("\n");
            for(int j =0;j<=maxIndex;j++){
                str.append(j+" ");
                for(int k = 0;k<=maxIndex;k++){
                    if(grilleBateau[j][k]==null && grilleTir[j][k]==null){
                        str.append(". ");
                    }
                    if(grilleBateau[j][k]==null && grilleTir[j][k]!=null){
                        str.append("! ");
                    }
                    if(montrerBateau ==false && grilleBateau[j][k]!=null && grilleTir[j][k]==null){
                        str.append(". ");
                    }
                    if(montrerBateau ==true && grilleBateau[j][k]!=null && grilleTir[j][k]==null){
                        str.append("B ");
                    }
                    if(grilleBateau[j][k]!=null && grilleTir[j][k]!=null){
                        str.append("X ");
                    }
                }
                str.append("\n");
            }
            return str.toString();


    }
}
