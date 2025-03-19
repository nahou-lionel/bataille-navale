package model;

import java.util.Scanner;

/**
 * La classe Humain représente un joueur humain dans le jeu de bataille navale.
 * Elle hérite de la classe Joueur et utilise la console pour interagir avec l'utilisateur.
 *
 * Cette classe permet au joueur humain de placer un bateau sur sa grille et de choisir
 * une position de tir en saisissant les informations via la console.
 */
public class Humain extends Joueur {
    /**
     * Scanner pour lire les entrées utilisateur depuis la console.
     */
    private Scanner sc;
    
    /**
     * Constructeur de la classe Humain.
     *
     * @param nom Le nom du joueur humain.
     * @param mer La grille de jeu associée à ce joueur.
     */
    public Humain(String nom, Mer mer) {
        super(nom, mer);
        sc = new Scanner(System.in);
    }

    /**
     * Permet au joueur humain de placer un bateau sur sa grille.
     * 
     * La méthode demande à l'utilisateur de saisir :
     * - La ligne de la position de début du bateau.
     * - La colonne de la position de début du bateau.
     * - L'orientation du bateau ('h' pour horizontal ou 'v' pour vertical).
     * 
     * Un bateau est créé avec la longueur spécifiée et est placé sur la grille si possible.
     *
     * @param longueur La longueur du bateau à placer.
     * @return true si le bateau a été placé avec succès, false sinon.
     */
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
        if (this.getMer().placerBateau(b)) {
            this.getFlotte().add(b);
            return true;
        }
        return false;
    }

    /**
     * Permet au joueur humain de choisir une position pour tirer.
     * 
     * La méthode demande à l'utilisateur de saisir :
     * - La ligne de tir.
     * - La colonne de tir.
     *
     * @return Un objet Position correspondant aux coordonnées saisies par l'utilisateur.
     */
    @Override
    public Position choisirPosTir() {
        System.out.println("Entrez la ligne de tir : ");
        int l = sc.nextInt();
        System.out.println("Entrez la colonne de tir : ");
        int c = sc.nextInt();
        return new Position(l, c);
    }
}
