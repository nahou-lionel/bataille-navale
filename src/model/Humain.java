package model;

public class Humain extends Joueur {
    private Position positionChoisie; // Pour stocker la position choisie par clic
    public Humain(String nom, Mer mer) {
        super(nom, mer);
    }

    // Méthode appelée par le MerMouseListener quand un clic est détecté
    public void setPositionChoisie(Position pos) {
        this.positionChoisie = pos;
    }
    

    @Override
    public Position choisirPosTir() {
      
        synchronized (this) {
            positionChoisie = null;
            
            try {
                // Attendre qu'une position soit choisie
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
            System.out.println("Position choisie : " + positionChoisie);
            return positionChoisie;
        }
    }

    @Override
    public void ajouterEcouteur(EcouteurModele e) {
        throw new UnsupportedOperationException("Unimplemented method 'ajouterEcouteur'");
    }

    @Override
    public void retirerEcouteur(EcouteurModele e) {
        throw new UnsupportedOperationException("Unimplemented method 'retirerEcouteur'");
    }

    @Override
    public void notifier() {
        throw new UnsupportedOperationException("Unimplemented method 'notifier'");
    }
}