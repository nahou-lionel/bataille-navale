package model;

public class Partie {
	private Joueur joueurCourrant;
	private Joueur joueur1;
	private Joueur joueur2;
	private int tailleGrille;
	private int[] longueurs;

	/**
	 * @param joueur1
	 * @param joueur2
	 * @param tailleGrille
	 * @param longueurs
	 */
	public Partie(Joueur joueur1, Joueur joueur2, int tailleGrille, int[] longueurs) {
		this.joueurCourrant = joueur1;
		this.joueur1 = joueur1;
		this.joueur2 = joueur2;
		this.tailleGrille = tailleGrille;
		this.longueurs = longueurs;
	}

	public boolean aGagene(Joueur j){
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
		
		if (aGagene(joueur1)) {
			return joueur1;
		}
		if (aGagene(joueur2)) {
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
		Mer merCourrant = this.joueurCourrant.getMer();
		Mer merAdv = (this.joueurCourrant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();

		System.out.println("Mer de " + this.joueurCourrant.getNom());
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

	public void executerTir(Position pos) {

		Mer merAdv = (this.joueurCourrant == this.joueur1) ? this.joueur2.getMer() : this.joueur1.getMer();
		this.joueurCourrant.tirer(merAdv, pos);

		// On change de joueur courant
		this.joueurCourrant = (this.joueurCourrant == this.joueur1) ? this.joueur2 : this.joueur1;
		;

	}

	/**
	 * @return the joueurCourrant
	 */
	public Joueur getJoueurCourrant() {
		return joueurCourrant;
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
	public int[] getLongueurs() {
		return longueurs;
	}

}
