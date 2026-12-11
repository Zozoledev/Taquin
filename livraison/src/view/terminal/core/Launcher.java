package view.terminal.core;
import main.main;

public class Launcher{

    int cpt = 0;
    private int[][] matrice;

    /**
     * CONSTRUCTEUR 
     * @param matrice matrice pour afficher
     */
    public Launcher(int[][] matrice){
        this.matrice = matrice;
    }


    /**
     * LANCE TOUT
     */
    public void Start(){
        Update();
    }

    /**
     * UPDTAE LA MATRICE
     */
    public void Update(){
        while(true){
            Render();
            System.out.print("Entrez la case a swap : ");
            
            if(main.scanner.hasNextInt()) main.test.swapNumber(main.scanner.nextInt());
            else{
                System.out.println("Erreur");
                main.scanner.next();
            }

        }
    }

    /**
     * AFFICHAGE
     */
    public void Render(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
        for(int i = 0; i < this.matrice.length; i++){
            for(int k = 0; k < this.matrice[i].length; k++){
                if(this.matrice[i][k] == -1){
                    System.out.printf("%-4s", " ");
                }
                else{
                    System.out.printf("%-4s", this.matrice[i][k]);
                }
            }
        System.out.print("\n");
        }
        cpt  = 0;
    }
}