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
        // attenteClic = true;
        // // Attendre que positionChoisie soit définie par le clic
        // while (positionChoisie == null) {
        //     try {
        //         Thread.sleep(100); // Attente de 100ms
        //     } catch (InterruptedException e) {
        //         e.printStackTrace();
        //     }
        // }
        // Position pos = positionChoisie;
        // positionChoisie = null; // Réinitialiser pour le prochain tour
        // attenteClic = false;
        // return pos;

        synchronized (this) {
            // Plus besoin de attenteClic = true
            positionChoisie = null;
            
            try {
                // Attendre qu'une position soit choisie
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
            System.out.println("Position choisie : " + positionChoisie);
            // Plus besoin de attenteClic = false
            return positionChoisie;
        }
    }

    @Override
    public void ajouterEcouteur(EcouteurModele e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ajouterEcouteur'");
    }

    @Override
    public void retirerEcouteur(EcouteurModele e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'retirerEcouteur'");
    }

    @Override
    public void notifier() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notifier'");
    }
}