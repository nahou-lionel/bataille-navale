package model;

import java.util.*;

public class JoueurAleatoireProba extends Joueur  {

    private int[][] grilleComptage;
    private double[][] grilleProba;
    private Integer[] longueurs;

    private int CHASSE = 0;
    private int CIBLE = 1;
    private int mode = CHASSE;

    private Queue<Position> cibles = new LinkedList<>();


    public JoueurAleatoireProba(String nom, Mer mer) {
        super(nom, mer);
        ecouteurs = new ArrayList<>();
        longueurs = new Integer[]{5, 4, 3, 3, 2};
        // grilleComptage = new int[mer.getTaille()][mer.getTaille()];
        grilleProba = new double[mer.getTaille()][mer.getTaille()];

    }

    // public int[][] getGrilleComptage() {
    //     return grilleComptage;
    // }

    public double[][] getGrilleProba() {
        return grilleProba;
    }

    private void calculerGrilleProba() {
        int taille = 10;
        grilleProba = new double[taille][taille];  // Réinitialisation
        
        List<Integer> longueursRestantes = new ArrayList<>();
        // Prendre les longueurs dans longueurs qui ne sont pas dans longueursCoules
        for (int l : longueurs) {
            if (!getLongueursAdvCoules().contains(l)) {
                longueursRestantes.add(l);
            }
        }

        for (int longueur : longueursRestantes) {
            for (int l = 0; l < taille; l++) {
                for (int c = 0; c < taille; c++) {
                    // Vérifier si le navire peut être placé horizontalement
                    if (c + longueur <= taille && peutPlacer(l, c, longueur, true)) {
                        for (int i = 0; i < longueur; i++) {
                            grilleProba[l][c + i] += 1;
                        }
                    }
                    // Vérifier si le navire peut être placé verticalement
                    if (l + longueur <= taille && peutPlacer(l, c, longueur, false)) {
                        for (int i = 0; i < longueur; i++) {
                            grilleProba[l + i][c] += 1;
                        }
                    }
                }
            }
        }
        normaliserGrille();
        notifier(); 
    }

    //Proba pondere
    private void calculerGrilleProba(Position posPlus) {
        int taille = 10;
        grilleProba = new double[taille][taille];  // Réinitialisation
        
        List<Integer> longueursRestantes = new ArrayList<>();
        // Prendre les longueurs dans longueurs qui ne sont pas dans longueursCoules
        for (int l : longueurs) {
            if (!getLongueursAdvCoules().contains(l)) {
                longueursRestantes.add(l);
            }
        }

        for (int longueur : longueursRestantes) {
            for (int l = 0; l < taille; l++) {
                for (int c = 0; c < taille; c++) {
                    // Vérifier si le navire peut être placé horizontalement
                    if (c + longueur <= taille && peutPlacer(l, c, longueur, true)) {
                        for (int i = 0; i < longueur; i++) {
                            grilleProba[l][c + i] += 1;
                        }
                    }
                    // Vérifier si le navire peut être placé verticalement
                    if (l + longueur <= taille && peutPlacer(l, c, longueur, false)) {
                        for (int i = 0; i < longueur; i++) {
                            grilleProba[l + i][c] += 1;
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
                            grilleProba[ni][nj] += 10;
                        }
                    }
                }
            }
        }

        normaliserGrille();
        notifier(); 
    }
    
    // Vérifie si un navire peut être placé sans chevaucher des tirs manqués ou coulés
    private boolean peutPlacer(int l, int c, int longueur, boolean horizontal) {
        for (int i = 0; i < longueur; i++) {
            int x = horizontal ? l : l + i;
            int y = horizontal ? c + i : c;
            if (getTirsEffectues()[x][y] != null && !getTirsEffectues()[x][y].getATouche()) {
                return false;  // Impossible de placer ici
            }
        }
        return true;
    }
    
    // Normalise la grille  
    private void normaliserGrille() {

        int somme = Arrays.stream(grilleComptage)
                          .flatMapToInt(Arrays::stream)
                          .sum();
    

        if (somme > 0) {
            for (int l = 0; l < grilleProba.length; l++) {
                for (int c = 0; c < grilleProba[l].length; c++) {
                    grilleProba[l][c] /= somme;
                }
            }
        }
    }
    

    private Position trouverMeilleureCible() {
        int taille = 10;
        double maxProba = -1;
        Position meilleureCible = null;
    
        for (int l = 0; l < taille; l++) {
            for (int c = 0; c < taille; c++) {
                if (getTirsEffectues()[l][c] == null && grilleProba[l][c] > maxProba) {
                    maxProba = grilleProba[l][c];
                    meilleureCible = new Position(l, c);
                }
            }
        }
        return meilleureCible;
    }

    private void changerMode() {
        if (mode == CHASSE) {
            if (historiqueTirs.size() > 0) {
                if (historiqueTirs.get(historiqueTirs.size() - 1).getATouche()) {
                    // System.out.println("Je suis passé en mode cible");
                    mode = CIBLE;
                }
            }
        } else if (mode == CIBLE) {
            if (cibles.isEmpty() ) {
                mode = CHASSE;
            }
        }
    }


    @Override
    public Position choisirPosTir() {

        changerMode();

        Position prochaineCible = null;

        if(mode == CHASSE){
            //On choisit une position aléatoire
            Random rand = new Random();
            int l = rand.nextInt(10);
            int c = rand.nextInt(10);
            prochaineCible = new Position(l, c);
            boolean parite = (l + c) % 2 == 0;
            while(getTirsEffectues()[l][c] != null || parite){ //On ne tire pas sur les cases paires
                l = rand.nextInt(10);
                c = rand.nextInt(10);
                parite = (l + c) % 2 == 0;
                prochaineCible = new Position(l, c);
            }

            // calculerGrilleProba();
            // System.out.println("Grille de proba : ");
            // for (double[] ligne : grilleProba) {
            //     System.out.println(Arrays.toString(ligne));
            // }
            // prochaineCible = trouverMeilleureCible();
            
        }
        else if (mode == CIBLE) {
            Tir dernierTir = historiqueTirs.get(historiqueTirs.size() - 1);
            System.out.println("Dernier tir : " + dernierTir);
            
            if (dernierTir.getATouche()) {
                // Si touché, on ajoute les adjacents s'ils n'ont pas été tirés
                Position pos = dernierTir.getPosition();
                int l = pos.getLigne();
                int c = pos.getColonne();
                ajouterCible(l - 1, c); // Haut
                ajouterCible(l + 1, c); // Bas
                ajouterCible(l, c - 1); // Gauche
                ajouterCible(l, c + 1); // Droite
                System.out.println("Cibles restantes avant choix : " + cibles);

            }
    
            // Sélection de la prochaine cible
            // if (!cibles.isEmpty()) {
            // } 
            prochaineCible = cibles.remove();
            // prochaineCible = cibles.remove();
            System.out.println("Prochaine cible : " + prochaineCible);
            System.out.println("Cibles restantes après choix : " + cibles);
            
        }

        return prochaineCible;

    }

    private Position choisirPosAleatoire() {
        Random rand = new Random();
        int l, c;
        do {
            l = rand.nextInt(10);
            c = rand.nextInt(10);
        } while (getTirsEffectues()[l][c] != null || (l + c) % 2 == 0);
        return new Position(l, c);
    }

    private void ajouterCible(int l, int c) {
        if (l >= 0 && l < 10 && c >= 0 && c < 10) {
            Position pos = new Position(l, c);
            if (getTirsEffectues()[l][c] == null && !cibles.contains(pos)) {
                cibles.add(pos);
            }
        }
    }

    private void ajouterCiblesAdjacentes(Position pos) {
        int l = pos.getLigne();
        int c = pos.getColonne();
        int taille = 10;
    
        if (l > 0 && getTirsEffectues()[l - 1][c] == null) cibles.add(new Position(l - 1, c));
        if (l < taille - 1 && getTirsEffectues()[l + 1][c] == null) cibles.add(new Position(l + 1, c));
        if (c > 0 && getTirsEffectues()[l][c - 1] == null) cibles.add(new Position(l, c - 1));
        if (c < taille - 1 && getTirsEffectues()[l][c + 1] == null) cibles.add(new Position(l, c + 1));
    }
    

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
