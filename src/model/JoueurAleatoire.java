package model;

import java.util.*;

public class JoueurAleatoire extends Joueur  {


    private int CHASSE = 0;
    private int CIBLE = 1;
    private int mode = CHASSE;
    private double[][] grilleProba = new double[10][10];

    private Queue<Position> cibles = new LinkedList<>();


    public JoueurAleatoire(String nom, Mer mer) {
        super(nom, mer);
        ecouteurs = new ArrayList<>();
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

    
    public double[][] getGrilleProba() {
        return grilleProba;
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
            prochaineCible = cibles.remove();
            
            
        }

        return prochaineCible;

    }

    private void ajouterCible(int l, int c) {
        if (l >= 0 && l < 10 && c >= 0 && c < 10) {
            Position pos = new Position(l, c);
            if (getTirsEffectues()[l][c] == null && !cibles.contains(pos)) {
                cibles.add(pos);
            }
        }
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
