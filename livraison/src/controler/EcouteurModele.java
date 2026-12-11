package controler;

public interface EcouteurModele {
    /**
     * Notifie quand le modele est a jour
     * @param source le modele
     */
    void modeleMisAJour(Object source);
}
