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
		//Placement des bateaux
		//Joueur 2
		this.partie.getJoueur2().placerBateauxAleatoirement(this.partie.getLongueurs());


		System.out.println(" ----- Debut de la partie ----");

		// Boucle de jeu
		while(!this.partie.estFini()) {


			Position pos = null;
			boolean tirValide; 
			
			do{
				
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
