package controler;

import java.util.*;


public abstract class AbstractModeleEcoutable implements ModeleEcoutable {
    protected List<EcouteurModele> ecouteurs = new ArrayList<>();

    @Override
    public void ajoutEcouteur(EcouteurModele e){
        ecouteurs.add(e);
    }

    @Override
    public void retraitEcouteur(EcouteurModele e){
        ecouteurs.remove(e);

    }

    /**
     * Methode qui est censé notifié toute les vues quand modele modifie la matrice
     */
   protected void fireChangement(){
    
    for(EcouteurModele e : ecouteurs){
        e.modeleMisAJour(this);
    }
   }

   

   

   

    
}
