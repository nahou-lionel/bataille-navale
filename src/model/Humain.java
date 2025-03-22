package model;

import java.util.Scanner;

public class Humain extends Joueur {
    Scanner sc;
    private Position positionChoisie; // Pour stocker la position choisie par clic
    private boolean attenteClic; // Pour savoir si on attend un clic
    private boolean GraphiqueActif = false;

    public void setGraphiqueActif(boolean actif) {
        this.GraphiqueActif = actif;
    }
    
    public Humain(String nom, Mer mer) {
        super(nom, mer);
        sc = new Scanner(System.in);
    }

    // Méthode appelée par le MerMouseListener quand un clic est détecté
    public void setPositionChoisie(Position pos) {
        if (attenteClic) {
            this.positionChoisie = pos;
        }
    }
    
    // Pour savoir si le joueur attend un clic
    public boolean estEnAttenteClic() {
        return attenteClic;
    }

    @Override
    public boolean placerBateau(int longueur) {

        System.out.println("Entrez la ligne de la position de debut du bateau : ");
        int l = sc.nextInt();
        System.out.println("Entrez la colonne de la position de debut du bateau : ");
        int c = sc.nextInt();
        Position pos = new Position(l, c);
        System.out.println("Entrez l'orientation du bateau (0/1) : ");
        boolean orientation = sc.nextInt() == 1;

        Bateau b = new Bateau(longueur, pos, orientation);
        if(this.getMer().placerBateau(b)) {
            this.getFlotte().add(b);
            return true;
        }
        return false;
    }

    @Override
    public Position choisirPosTir() {
        // Mode graphique
        if (GraphiqueActif) {
            attenteClic = true;
            // Attendre que positionChoisie soit définie par le clic
            while (positionChoisie == null) {
                try {
                    Thread.sleep(100); // Attente de 100ms
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            Position pos = positionChoisie;
            positionChoisie = null; // Réinitialiser pour le prochain tour
            attenteClic = false;
            return pos;
        } 
        // Mode console (ancien code)
        else {
            System.out.println("Entrez la ligne de tir : ");
            int l = sc.nextInt();
            System.out.println("Entrez la colonne de tir : ");
            int c = sc.nextInt();
            return new Position(l, c);
        }    
    }
}