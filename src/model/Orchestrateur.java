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
		//Joueur 2
		this.partie.getJoueur2().placerBateauxAleatoirement(this.partie.getLongueurs());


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
