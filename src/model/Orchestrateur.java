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
		for(int i = 0; i < this.partie.getLongueurs().length; i++) {
			//Placement du bateau du joueur 1
			System.out.println("*****Joueur 1 : Placement du bateau de longueur " + this.partie.getLongueurs()[i] + "*****");
			this.partie.getJoueur1().getMer().afficherMer(true);
			while(!this.partie.getJoueur1().placerBateau(this.partie.getLongueurs()[i])) {
				System.out.println("Placement impossible, recommencez");
			}

			System.out.println("---- MER JOUEUR 1----");
			this.partie.getJoueur1().getMer().afficherMer(true);

			//Placement du bateau du joueur 2
			System.out.println("*****Joueur 2 : Placement du bateau de longueur " + this.partie.getLongueurs()[i] +"*****");
			this.partie.getJoueur1().getMer().afficherMer(false);

			while(!this.partie.getJoueur2().placerBateau(this.partie.getLongueurs()[i])) {
				System.out.println("Placement impossible, recommencez");
			}

			System.out.println("---- MER JOUEUR 2----");
			this.partie.getJoueur2().getMer().afficherMer(true);

		}

		System.out.println(" ----- Debut de la partie ----");

		// Boucle de jeu
		while(!this.partie.estFini()) {
		
			System.out.println("Tour du joueur " + this.partie.getjoueurCourant().getNom());
		
			// Le joueur courant choisit la position du tir
			
			Position pos = this.partie.getjoueurCourant().choisirPosTir();
			
			// Afficher la situation avant le tir
			// System.out.println("Situation avant le tir :");
			this.partie.afficherSituation();
		
			// Sauvegarder le joueur courant
			Joueur joueurTirant = this.partie.getjoueurCourant();
			
			// Exécuter le tir (change le joueur courant)
			while ( pos == null || !this.partie.executerTir(pos)) { // Tant que le tir n'est pas valide
				// System.out.println("Tir impossible, recommencez");
				// Le joueur courant choisit la position du tir
				pos = this.partie.getjoueurCourant().choisirPosTir();
				
			}
			
			// Afficher la situation après le tir avec le contexte du joueur qui a tiré
			System.out.println("Résultat du tir de " + joueurTirant.getNom() + " :");
			// Créer une méthode pour afficher la situation avec un joueur spécifique
			this.partie.afficherSituationPourJoueur(joueurTirant);
		}
		System.out.println("Le gagnant est " + this.partie.gagnant().getNom());
	}
	
}
