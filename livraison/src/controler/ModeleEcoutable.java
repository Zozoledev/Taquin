package controler;

import java.util.*;

public interface ModeleEcoutable {
    /**
     * Ajouter un ecouteur a la liste Ecouteur Modele
     * @param e ecouteur en question
     */
    public void ajoutEcouteur(EcouteurModele e);

    /**
     * Retirer un ecouteur a la liste Ecouteur Modele
     * @param e ecouteur en question
     */
    public void retraitEcouteur(EcouteurModele e);


    
}
