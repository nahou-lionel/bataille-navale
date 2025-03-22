package model;

import java.util.List;

public abstract class AbstractModeleEcoutable {
    List<EcouteurModele> ecouteurs;
    public abstract void ajouterEcouteur(EcouteurModele e);
    public abstract void retirerEcouteur(EcouteurModele e);
    public abstract void notifier();
}
