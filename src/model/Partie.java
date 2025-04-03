package model;

public class Partie {
	private Joueur joueurCourant;
	private Joueur joueur1;
	private Joueur joueur2;
	private int tailleGrille;
	private Integer[] longueurs;

	/**
	 * @param joueur1
	 * @param joueur2
	 * @param tailleGrille
	 * @param longueurs
	 */
	public Partie(Joueur joueur1, Joueur joueur2, int tailleGrille, Integer[] longueurs) {
		this.joueurCourant = joueur1;
		this.joueur1 = joueur1;
		this.joueur2 = joueur2;
		this.tailleGrille = tailleGrille;
		this.longueurs = longueurs;
	}

	public boolean aGagne(Joueur j){
		Joueur jAdv = (j == joueur1) ? joueur2 : joueur1;

		for(Bateau b : jAdv.getFlotte()) {
			if(!b.getEstCoule()) { //Si un bateau n'est pas couler on a plus besoin de vérifier les autres
				return false;
				// break;
			}
		}
		return true;
	
	}

	public Joueur gagnant() {
		if(joueur1.getFlotte().isEmpty() && joueur2.getFlotte().isEmpty()) {
			return null;
		}
		
		if (aGagne(joueur1)) {
			return joueur1;
		}
		if (aGagne(joueur2)) {
			return joueur2;
		}
		
		return null;
	}

	public boolean estFini() {
		if (this.gagnant() == null)
			return false;
		return true;
	}

	public void afficherSituation() {
		// Pour le joueur courant afficher sa mer avec l'emplacemnt des bateaux et les tirs qu'il a recu sur sa mer 
		// et afficher la mer de l'adversaire avec les tirs qu'il a effectué
		Mer merCourrant = this.joueurCourant.getMer();
		Mer merAdv = (this.joueurCourant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();

		System.out.println("Mer de " + this.joueurCourant.getNom());
		merCourrant.afficherMer(true);
		System.out.println("Mer de l'adversaire");
		merAdv.afficherMer(false);

	}

	public void afficherSituationPourJoueur(Joueur joueur) {
		Mer merJoueur = joueur.getMer();
		Mer merAdv = (joueur == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();
	
		System.out.println("Mer de " + joueur.getNom());
		merJoueur.afficherMer(true);
		System.out.println("Mer de l'adversaire");
		merAdv.afficherMer(false);
	}

	public boolean executerTir(Position pos) {
		if(pos == null){
			return false;
		}
		Mer merAdv = (this.joueurCourant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();
		Joueur joueurAdv = (this.joueurCourant == this.joueur1) ? this.joueur2 : this.joueur1;
		Tir resultaTir = this.joueurCourant.tirer(merAdv, pos);

		// On met à jour la grille de tirs effectués du joueur courant
		this.joueurCourant.getTirsEffectues()[pos.getLigne()][pos.getColonne()] = resultaTir;

		if (resultaTir != null) {			
			//Mettre a jour les bateaux coulés
			this.joueurCourant.getHistoriqueTirs().add(resultaTir);
			for(Bateau b : joueurAdv.getFlotte()) {
				if(b.getEstCoule()) {
					this.joueurCourant.getLongueursAdvCoules().add(b.getLongueur());
				}
			}

			this.joueurCourant = (this.joueurCourant == this.joueur1) ? this.joueur2 : this.joueur1;

			return true;
		}
		return false;
	}

	/**
	 * @return the joueurCourant
	 */
	public Joueur getjoueurCourant() {
		return joueurCourant;
	}

	/**
	 * @return the joueur1
	 */
	public Joueur getJoueur1() {
		return joueur1;
	}

	/**
	 * @return the joueur2
	 */
	public Joueur getJoueur2() {
		return joueur2;
	}

	/**
	 * @return the tailleGrille
	 */
	public int getTailleGrille() {
		return tailleGrille;
	}

	/**
	 * @return the longueurs
	 */
	public Integer[] getLongueurs() {
		return longueurs;
	}

}
