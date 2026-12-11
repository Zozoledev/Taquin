package controler;
import modele.*;

public class Controller {
    private Matrice modele;

    /**
     * CONSTUCTEUR
     * @param m modele
     */
    public Controller(Matrice m){
        this.modele = m;
    }

    /**
     * Quand Z est pressée notifie le modele
     */
    public void pressUp(){
        modele.pressUp();
    }

    /**
     * Quand S est pressé notifie le modele
     */
   public void pressDown(){
       modele.pressDown();
   }

   /**
    * Quand Q est pressé notifie le modele 
    */
   public void pressLeft(){
     modele.pressLeft();
   }

   /**
    * Quand D est pressé notifie le modele
    */
   public void pressRight(){
    modele.pressRight();
   }

    
    
}
