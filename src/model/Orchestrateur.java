/**
 * 
 */
package model;

/**
 * 
 */
public class Orchestrateur {
	Partie partie;

	/**
	 * @param partie
	 */
	public Orchestrateur(Partie partie) {
		this.partie = partie;
	}
	
	public void jouer() {
		System.out.println(this.partie.gagnant());

		//Placement des bateaux

		//Joueur 1
		// this.partie.getJoueur1().placerBateau(5, new Position(0, 9), false);
		// this.partie.getJoueur1().placerBateau(4, new Position(5, 3), true);
		// this.partie.getJoueur1().placerBateau(3, new Position(4, 1), true);
		// this.partie.getJoueur1().placerBateau(3, new Position(3, 6), true);
		// this.partie.getJoueur1().placerBateau(2, new Position(0, 9), false);
		// this.partie.getJoueur1().placerBateau(2, new Position(9, 5), true);


		//Joueur 2
		this.partie.getJoueur2().placerBateau(5, new Position(0, 9), false);
		this.partie.getJoueur2().placerBateau(4, new Position(5, 3), true);
		this.partie.getJoueur2().placerBateau(3, new Position(4, 1), true);
		// this.partie.getJoueur2().placerBateau(3, new Position(3, 6), true);
		this.partie.getJoueur2().placerBateau(2, new Position(0, 0), true);
		// this.partie.getJoueur2().placerBateau(2, new Position(0, 0), true);


		// for(int i = 0; i < this.partie.getLongueurs().length; i++) {
		// 	//Placement du bateau du joueur 1
		// 	System.out.println("*****Joueur 1 : Placement du bateau de longueur " + this.partie.getLongueurs()[i] + "*****");
		// 	this.partie.getJoueur1().getMer().afficherMer(true);
		// 	while(!this.partie.getJoueur1().placerBateau(this.partie.getLongueurs()[i])) {
		// 		System.out.println("Placement impossible, recommencez");
		// 	}

		// 	System.out.println("---- MER JOUEUR 1----");
		// 	this.partie.getJoueur1().getMer().afficherMer(true);

		// 	//Placement du bateau du joueur 2
		// 	System.out.println("*****Joueur 2 : Placement du bateau de longueur " + this.partie.getLongueurs()[i] +"*****");
		// 	this.partie.getJoueur1().getMer().afficherMer(false);

		// 	while(!this.partie.getJoueur2().placerBateau(this.partie.getLongueurs()[i])) {
		// 		System.out.println("Placement impossible, recommencez");
		// 	}

		// 	System.out.println("---- MER JOUEUR 2----");
		// 	this.partie.getJoueur2().getMer().afficherMer(true);

		// }

		System.out.println(" ----- Debut de la partie ----");

		// Boucle de jeu
		// int i = 0;
		while(!this.partie.estFini()) {
		
			// System.out.println("Tour du joueur " + this.partie.getjoueurCourant().getNom());
		
			// Le joueur courant choisit la position du tir
			
			// Position pos = this.partie.getjoueurCourant().choisirPosTir();
			
			// Afficher la situation avant le tir
			// System.out.println("Situation avant le tir :");
			// this.partie.afficherSituation();
		
			// Sauvegarder le joueur courant
			// Joueur joueurTirant = this.partie.getjoueurCourant();
			
			// Exécuter le tir (change le joueur courant)

			Position pos = null;
			boolean tirValide; 
			
			do{
				// if (i == 1) {
				// 	if(joueurTirant instanceof JoueurAleatoire) {
				// 		pos = this.partie.getjoueurCourant().choisirPosTir();
				// 		tirValide = this.partie.executerTir(pos);
				// 	}
				// }
				// i++;

				// System.out.println("Iteration : " + i);
				
				pos = this.partie.getjoueurCourant().choisirPosTir();
				tirValide = this.partie.executerTir(pos);


			}while(!tirValide);

		}
		System.out.println("Le gagnant est " + this.partie.gagnant().getNom());
	}
	public Partie getPartie(){
		return this.partie;
	}
}
