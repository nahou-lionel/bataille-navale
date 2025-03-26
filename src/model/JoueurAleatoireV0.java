package model;

import java.util.*;

public class JoueurAleatoireV0 extends Joueur  {

    private int[][] grilleComptage;
    private double[][] grilleProba;
    private Integer[] longueurs;
    

    public JoueurAleatoireV0(String nom, Mer mer) {
        super(nom, mer);
        ecouteurs = new ArrayList<>();
        longueurs = new Integer[]{5, 4, 3, 3, 2};
        grilleComptage = new int[mer.getTaille()][mer.getTaille()];
        grilleProba = new double[mer.getTaille()][mer.getTaille()];
        //On recalcule les probabilités
        // calculerProba(longueurs);
    }

    public int[][] getGrilleComptage() {
        return grilleComptage;
    }

    public double[][] getGrilleProba() {
        return grilleProba;
    }

    private void calculerProba( List<Integer> longueursRestantes) {
    
        System.out.println("Les longueurs restantes sont : " + longueursRestantes);

        int taille = grilleComptage.length;
        
        // Remise à zéro de grilleComptage
        for (int i = 0; i < taille; i++) {
            Arrays.fill(grilleComptage[i], 0);
        }
    
        // Calcul des positions valides pour chaque longueur
        for (int l : longueursRestantes) {
            for (int i = 0; i < taille; i++) {
                for (int j = 0; j <= taille - l; j++) {
                    if (estPositionValide(new Position(i, j), l, true)) {
                        for (int k = 0; k < l; k++) { // ici tu oubliais la dernière case du bateau
                            grilleComptage[i][j + k] += 1;
                        }
                    }
                    if (estPositionValide(new Position(j, i), l, false)) {
                        for (int k = 0; k < l; k++) {
                            grilleComptage[j + k][i] += 1;
                        }
                    }
                }
            }
        }
    
        // Boost des cases adjacentes après un tir réussi
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (tirsEffectues[i][j] != null && tirsEffectues[i][j].getATouche()) {
                    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                    for (int[] d : directions) {
                        int ni = i + d[0], nj = j + d[1];
                        if (ni >= 0 && ni < taille && nj >= 0 && nj < taille && tirsEffectues[ni][nj] == null) {
                            grilleComptage[ni][nj] += 10;
                        }
                    }
                }
            }
        }


    
        // Normalisation
        int total = Arrays.stream(grilleComptage)
                          .flatMapToInt(Arrays::stream)
                          .sum();
    
        if (total > 0) { // Évite une division par zéro
            for (int i = 0; i < taille; i++) {
                for (int j = 0; j < taille; j++) {
                    grilleProba[i][j] = (double) grilleComptage[i][j] / total;
                }
            }
        }
        
        notifier();
        
    }

    private boolean estPositionValide(Position p, int longueur, boolean estHorizontal) {
        int deltaLigne = 0;
        int deltaColonne = 0;
        int tailleGrille = 10;
    
        if (estHorizontal) {
            deltaColonne = 1;
        } else {
            deltaLigne = 1;
        }
    
        int l0 = p.getLigne();
        int c0 = p.getColonne();
    
        // Vérifier chaque case du bateau
        for (int i = 0; i < longueur; i++) {
            int l = l0 + i * deltaLigne;
            int c = c0 + i * deltaColonne;
    
            // Vérifier si les limites de la grille sont respectées
            if (l < 0 || l >= tailleGrille || c < 0 || c >= tailleGrille) {
                return false;
            }
    
            // // Vérifier s'il y a un tir raté sur l'une des cases
            if (getTirsEffectues()[l][c] != null ) {
                return false;  // Position invalide si un tir raté existe
            }
        }
    
    
        return true;
    }

    static Position findMax(double mat[][]) {
        List<Position> meilleuresCases = new ArrayList<>();
        double maxProba = Double.MIN_VALUE;
    
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] > maxProba) {
                    maxProba = mat[i][j];
                }
            }
        }
    
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] >= maxProba * 0.9) { // Prend aussi des cases légèrement inférieures au max
                    meilleuresCases.add(new Position(i, j));
                }
            }
        }
    
        Random rand = new Random();
        return meilleuresCases.get(rand.nextInt(meilleuresCases.size())); // Choix aléatoire parmi les meilleures
    }

    @Override
    public Position choisirPosTir() {

        //Remplir la liste des longueurs restantes
        List<Integer> longueursRestantes = new ArrayList<>();
        // Prendre les longueurs dans longueurs qui ne sont pas dans longueursCoules
        for (int l : longueurs) {
            if (!getLongueursAdvCoules().contains(l)) {
                longueursRestantes.add(l);
            }
        }

        // System.out.println("Grille de proba");
        // System.out.println(Arrays.deepToString(grilleComptage));


        
        //On recalcule les probabilités
        calculerProba(longueursRestantes);
        

        //Choisir la case de la grile avec la probabilité la plus élevée

        Position pos = findMax(grilleProba);
        // System.out.println("Position choisie : " + pos);


        return pos;

    }

    // @Override
    // public boolean placerBateau(int longueur, Position pos, boolean estHorizontal) {
    //     throw new UnsupportedOperationException("Unimplemented method 'placerBateau'");
    // }

    @Override
    public void ajouterEcouteur(EcouteurModele e) {
        ecouteurs.add(e);
    }

    @Override
    public void retirerEcouteur(EcouteurModele e) {
        ecouteurs.remove(e);
    }

    @Override
    public void notifier() {
        for (EcouteurModele e : ecouteurs) {
            e.modeleMisAJour(this);
        }
    }
    
}
