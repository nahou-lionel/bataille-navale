package model;

import java.util.Scanner;

public class Humain extends Joueur {
    Scanner sc;
    
    public Humain(String nom, Mer mer) {
        super(nom, mer);
        sc = new Scanner(System.in);
    }

    @Override
    public boolean placerBateau(int longueur) {

        System.out.println("Entrez la ligne de la position de debut du bateau : ");
        int l = sc.nextInt();
        System.out.println("Entrez la colonne de la position de debut du bateau : ");
        int c = sc.nextInt();
        Position pos = new Position(l, c);
        System.out.println("Entrez l'orientation du bateau (h/v) : ");
        char orientation = sc.next().charAt(0);


        Bateau b = new Bateau(longueur, pos, orientation);
        if(this.getMer().placerBateau(b)) {
            this.getFlotte().add(b);
            return true;
        }
        return false;
    }

    @Override
    public Position choisirPosTir() {
        System.out.println("Entrez la ligne de tir : ");
        int l = sc.nextInt();
        System.out.println("Entrez la colonne de tir : ");
        int c = sc.nextInt();
        return new Position(l, c);
    }

    

    
}