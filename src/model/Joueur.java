package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * La classe Joueur représente un joueur dans le jeu de bataille navale.
 * Elle possède un nom, une grille de jeu (Mer) et une flotte de bateaux.
 */
public abstract class Joueur extends AbstractModeleEcoutable {
    // Nom du joueur
    private String nom;
    // La grille de jeu du joueur
    private Mer mer;
    // La flotte de bateaux du joueur
    private List<Bateau> flotte;
    protected Tir[][] tirsEffectues;
    protected List<Integer> longueursAdvCoules;
    protected List<Tir> historiqueTirs = new ArrayList<>();
    
    /**
     * Constructeur de la classe Joueur.
     *
     * @param nom   Le nom du joueur.
     * @param mer   La grille de jeu associée au joueur.
     * @param flotte La liste initiale de bateaux (la flotte) du joueur.
     */
    public Joueur(String nom, Mer mer) {
        this.nom = nom;
        this.mer = mer;
        this.flotte = new ArrayList<Bateau>();
        this.tirsEffectues = new Tir[mer.getTaille()][mer.getTaille()];
        this.longueursAdvCoules = new ArrayList<Integer>();
    }
    
    public Tir[][] getTirsEffectues() {
        return this.tirsEffectues;
    }

    public List<Integer> getLongueursAdvCoules() {
        return longueursAdvCoules;
    }

    public List<Tir> getHistoriqueTirs() {
        return historiqueTirs;
    }

    /**
     * Retire un bateau de la flotte et de la mer.
    *
    * @param bateau Le bateau à retirer
    */
    public void retirerBateau(Bateau bateau) {
        flotte.remove(bateau);
        mer.retirerBateau(bateau);
    }
    
    /**
     * Effectue un tir sur la grille adverse.
     *
     * @param merAdv La grille adverse (objet de type Mer).
     * @param pos    La position du tir.
     */
    public Tir tirer(Mer merAdv, Position pos) {
        return merAdv.placertir(pos);
    }
    
    /**
     * Retourne le nom du joueur.
     *
     * @return Le nom du joueur.
     */
    public String getNom() {
        return nom;
    }
    
    /**
     * Retourne la grille (Mer) associée au joueur.
     *
     * @return L'objet Mer.
     */
    public Mer getMer() {
        return mer;
    }
    
    /**
     * Retourne la flotte (liste de bateaux) du joueur.
     *
     * @return La liste des bateaux.
     */
    public List<Bateau> getFlotte() {
        return flotte;
    }


    /**
     * Permet de placer un bateau sur la grille du joueur.
     *
     * @param longueur    La longueur du bateau.
     */


    // abstract public boolean placerBateau(int longueur,  Position pos, boolean estHorizontal);
    public boolean placerBateau(int longueur, Position pos, boolean estHorizontal) {
        Bateau b = new Bateau(longueur, pos, estHorizontal);
        if(this.getMer().placerBateau(b)) {
            this.getFlotte().add(b);
            return true;
        }
        return false;
    }

    /**
     * Permet au joueur de choisir une position pour tirer.
     * Dans cette implémentation, la position est choisie aléatoirement parmi
     * les positions disponibles sur la grille.
     *
     * @return Un objet Position correspondant à la position choisie.
     */
    abstract public Position choisirPosTir();

    @Override
    public int hashCode() {
        return Objects.hash(nom, mer, flotte);
    }   

    /**
     * Place aléatoirement tous les bateaux de la flotte du joueur.
     * Continue d'essayer jusqu'à ce que tous les bateaux soient placés avec succès.
     * 
     * @param longueursBateaux Tableau contenant les longueurs des bateaux à placer
     */
    public void placerBateauxAleatoirement(Integer[] longueursBateaux) {
        // On vide d'abord la flotte et la mer pour éviter des conflits
        for (Bateau bateau : new ArrayList<>(flotte)) {
            retirerBateau(bateau);
        }
        
        java.util.Random random = new java.util.Random();
        int tailleMer = mer.getTaille();
        
        // Pour chaque longueur de bateau à placer
        for (int longueur : longueursBateaux) {
            boolean bateauPlace = false;
            
            // Continue d'essayer jusqu'à ce que le bateau soit placé
            while (!bateauPlace) {
                // Choix aléatoire de l'orientation
                boolean estHorizontal = random.nextBoolean();
                
                // Calcul des limites pour le placement en fonction de l'orientation
                int maxX = estHorizontal ? tailleMer - longueur : tailleMer - 1;
                int maxY = estHorizontal ? tailleMer - 1 : tailleMer - longueur;
                
                if (maxX < 0 || maxY < 0) {
                    // Si les dimensions ne permettent pas de placer ce bateau, on passe au suivant
                    continue;
                }
                
                // Génération d'une position aléatoire valide
                int x = random.nextInt(maxX + 1);
                int y = random.nextInt(maxY + 1);
                Position pos = new Position(x, y);
                
                // Tentative de placement
                bateauPlace = placerBateau(longueur, pos, estHorizontal);
            }
        }
    }


    @Override
    public String toString() {
        return "Joueur{" +
                "nom='" + nom + '\'' +
                ", mer=" + mer +
                ", flotte=" + flotte +
                '}';
    }

    

}

