package model;

/**
 * Interface représentant un écouteur de modèle.
 * Les classes implémentant cette interface peuvent être notifiées lorsque le modèle est mis à jour.
 */
public interface EcouteurModele {
    /**
     * Méthode appelée lorsque le modèle est mis à jour.
     *
     * @param source La source du modèle qui a été mis à jour.
     */
    public void modeleMisAJour(AbstractModeleEcoutable source);   
}