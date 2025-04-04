package model;

import java.util.List;

/**
 * Classe abstraite représentant un modèle écoutable.
 * Permet de gérer une liste d'écouteurs et de notifier ces derniers lorsque le modèle est mis à jour.
 */
public abstract class AbstractModeleEcoutable {
    /**
     * Liste des écouteurs associés au modèle.
     */
    List<EcouteurModele> ecouteurs;

    /**
     * Ajoute un écouteur au modèle.
     *
     * @param e L'écouteur à ajouter.
     */
    public abstract void ajouterEcouteur(EcouteurModele e);

    /**
     * Retire un écouteur du modèle.
     *
     * @param e L'écouteur à retirer.
     */
    public abstract void retirerEcouteur(EcouteurModele e);

    /**
     * Notifie tous les écouteurs que le modèle a été mis à jour.
     */
    public abstract void notifier();
}