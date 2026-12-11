package modele;

import controler.*;
import view.graphic.core.*;
import java.util.*;

import main.main;


/**
 * Modèle du programme. Représentation d'une matrice avec ses opérations.
 * @author Lavenant Riwan
 * @author Legris Yael
 * @author Renouf Jules
 * @author Mottier Enzo
 * @version 1.0
*/
public class Matrice extends AbstractModeleEcoutable {

    /**
     * matrice principal
     */
    private int[][] matrice;
    /**
     * largeur de la matrice 
     */
    private int largeur;
    /**
     * hauteur de la matrice
     */
    private int hauteur;
    /**
     * compteur du nombre de coup fait par l'utilisateur
     */
    public int cpt = 0;

    /**
     * CONSTRUCTEUR DU MODELE
     * @param m hauteur de la matrice
     * @param n largeur de la matrice
     */
    public Matrice(int m, int n){
        this.matrice = new int[m][n];
        int cpt = 0;
        for(int i=0; i<m; i++){
            for(int y=0; y<n; y++){
                this.matrice[i][y] = cpt;
                cpt++;
            }
        }
        this.hauteur = m;
        this.largeur = n;
        this.matrice[m-1][n-1] = -1;
    }

    
    /*----------------------------------
    -------- VERIFICATION --------------
    -----------------------------------*/
    /**
     * Regarde si une case peut etre swap correctement sans depasser la matrice
     * @param before coordonnée valeur a swap
     * @param after coordonnée valeur avec qui swap
     * @return un boolean si true la case peut etre swap avec after
     */
    public boolean canSwap(int[] before, int[] after){
        return Math.abs(before[0] - after[0]) + Math.abs(before[1] - after[1]) == 1;
    }
    
    /**
     * Regarde si la case est situé a un coin de la matrice 
     * @param position coordonées d'une case
     * @return boolean si true = les coordonée sont a un coin
     */
    public boolean isItinCorner(int[] position){
        int x = position[0];
        int y = position[1];
        return (x == 0 && y == 0) || (x == 0 && y == this.largeur - 1) || (x == this.hauteur - 1 && y == 0) || (x == this.hauteur - 1 && y == this.largeur - 1);
    }

    /**
     * Regarde si la case est a bord de la matrice 
     * @param position coordonee d'une case
     * @return boolean si true alors la case est situé a un bord
     */
    public boolean isInborder(int[] position){
        int x = position[0];
        int y = position[1];
        return x == 0 || x == this.hauteur - 1 || y == 0 || y == this.largeur - 1;
    }

    /**
     * Verification si la matrice est trié dans l'ordre croissant 
     * @return boolean si true alors elle est trié dans l'ordre croissant
     */
    public boolean playerhaswin(){
        int cpt = 0;
        for(int i = 0; i < this.hauteur; i++){
            for(int j = 0; j < this.largeur; j++){
                if(this.matrice[i][j] != cpt && this.matrice[i][j] != -1) return false;
                cpt++;

            }
        }
        return true;
    }



    /* ----------------------------------
        ----    SEARCH AN ELEMENT -------
        ---------------------------------
     */

    /**
     * Cherche la position de la case ou la valeur = -1
     * @return les coordonnées de la case ou la valeur = -1
     */
    public int[] searchVoidPosition(){
        for(int i = 0; i < this.hauteur; i++ ){
            for(int j = 0; j < this.largeur; j++){
                if(this.matrice[i][j] == -1){
                    int[] voidposition = {i , j};
                    return voidposition;
                }
            }
       }
       return null;

    }

    /**
     * Regarde autour d'une case (il faut que la valeur de la case soit different de -1) si autour d'elle -1 est present
     * @param position coordonee de la case a regarder
     * @return un tableau a 2 dimension si autour de la case il y a la case avec la valeur -1 sinon elle renvoie un null
     */
    public int[] voidAround(int[] position){
        int x = position[0];
        int y = position[1];
        if(this.matrice[x][y] != -1){
            for(int i = x - 1; i <= x + 1; i++){
                for(int j = y - 1; j <= y + 1; j++){
                    if(i >= 0 && i < this.hauteur && j >= 0 && j < this.largeur){
                        if(this.matrice[i][j] == -1){
                            int[] voidposition = {i , j};
                            return voidposition;
                        }
                    }
                }
            }
        }

        return null;

    }   


    /**
     * Retourne un taleau des numéro (valeur de la case) qui sont situé autour de la case -1 en evitant les diagonales et en evitant les sorties de matrice
     * @return un tableau de int si sa fonctionne sinon il y a une erreur
     */
    public int[] numberAroundvoid(){
        int[] voidposition = searchVoidPosition();
        boolean void_in_Corner_Or_Border = isItinCorner(voidposition);
        int longue;
        if(void_in_Corner_Or_Border == false){
            void_in_Corner_Or_Border = isInborder(voidposition);
            if(!void_in_Corner_Or_Border){
                longue = 4;
            }else{
                longue = 3;
            }
        }else{
            longue = 2;
            
        }
        int[] numberaround = new int[longue];
        int x = voidposition[0];
        int y = voidposition[1];
        if(voidposition != null){
            switch(longue){
                case 2 : 
                    if(x == 0 && y == 0){
                        numberaround[0] = this.matrice[x + 1][y];
                        numberaround[1] = this.matrice[x][y+1];
                        return numberaround;
                        
                    }
                    if(x == 0 && y == this.largeur -1){
                        numberaround[0] = this.matrice[x+1][y];
                        numberaround[1] = this.matrice[x][y-1];
                        return numberaround;
                    }
                    if(x == this.hauteur - 1 && y == 0){
                        numberaround[0] = this.matrice[x - 1][y];
                        numberaround[1] = this.matrice[x][y+1];
                        return numberaround;
                    }
                    if(x == this.hauteur - 1 && y == this.largeur - 1){
                        numberaround[0] = this.matrice[x-1][y];
                        numberaround[1] = this.matrice[x][y-1];
                        return numberaround;

                    }
                    break;
                case 3 :
                    if(x == 0){
                        numberaround[0] = this.matrice[x][y-1];
                        numberaround[1] = this.matrice[x+1][y];
                        numberaround[2] = this.matrice[x][y+1];
                        return numberaround;
                    }
                    if(x == this.hauteur - 1){
                        numberaround[0] = this.matrice[x][y-1];
                        numberaround[1] = this.matrice[x-1][y];
                        numberaround[2] = this.matrice[x][y+1];
                        return numberaround;
                    }
                    if(y == 0){
                        numberaround[0] = this.matrice[x][y+1];
                        numberaround[1] = this.matrice[x-1][y];
                        numberaround[2] = this.matrice[x+1][y];
                        return numberaround;
                        
                    }
                    if(y == this.largeur - 1){
                        numberaround[0] = this.matrice[x][y-1];
                        numberaround[1] = this.matrice[x-1][y];
                        numberaround[2] = this.matrice[x+1][y];
                        return numberaround;
                        
                    }
                    break;
                case 4 :
                    numberaround[0] = this.matrice[x][y-1];
                    numberaround[1] = this.matrice[x-1][y];
                    numberaround[2] = this.matrice[x+1][y];
                    numberaround[3] = this.matrice[x][y+1];
                    return numberaround;                   

                    

            }
        }
        return null;
    }


    /*-------------- ----------------
    ----------RANDOMMIZER------------
    --------------------------------
     */

    /**
     * Melange la matrice 
     */
    public void randomMizer(){
        int[] co = {this.hauteur-1, this.largeur-1}; // position du vide
        Random random = new Random();
        for(int i = 0; i < 1000; i++){
            int[][] allValid = AllSwitch(co);
            if(allValid.length > 0 && allValid[0] != null){
                int r = random.nextInt(allValid.length);
                swap(co, allValid[r]);
                co = allValid[r];
            }
            fireChangement();
        }
        
    }

    /**
     * SI VOUS VOYEZ CETTE FONCTION CA VEUT DIRE QUELLE A OUBLIE DETTRE SUPPRIME ELLE NE SERT A RIEN
     * @param x
     */
    public void melange(int x){
        int[] co = {this.hauteur-1,this.largeur-1}; // cordoné de -1
        Random randomNumbers = new Random();
        for(int i=0; i<x; i++){
            int[][] all = AllSwitch(co);
            int r = randomNumbers.nextInt(all.length);
            swap(co, all[r]);
            co = all[r];
        }
        fireChangement();
        
    }

    /**
     * elle retourne toutes les positions autour d'une case donnée où on peut faire swap
     * @param pose coordonnées de la case ou tout les position sont possibles
     * @return tableau ou contenant toutes les positions valides pour faire swap
     */
    public int[][] AllSwitch(int[] pose){
        ArrayList<int[]> validPositions = new ArrayList<>();
        for(int i=-1; i<2; i++){
            for(int y=-1; y<2; y++){
                if(i != 0 || y != 0){ // ignorer la position du vide lui-même
                    if(pose[0]+i < this.hauteur && pose[0]+i >= 0){
                        if(pose[1]+y < this.largeur && pose[1]+y >= 0){
                            validPositions.add(new int[]{pose[0]+i, pose[1]+y});
                        }
                    }
                }
            }
        }
        int[][] result = new int[validPositions.size()][];
        for(int i = 0; i < validPositions.size(); i++){
            result[i] = validPositions.get(i);
        }
        fireChangement();
        return result;
    }

    

    /*
    --------------------------------
    ----- MODIFICATION MATRICE------
    --------------------------------
     */

    /**
     * Recupere la valeur d'une est swap cette valeur entre elle et la case -1 si possible (il faut que la -1 soit a cote de la valeur a swap)
     * @param n1 numero a swap
     */
    public void swapNumber(int n1){
        System.out.println("SWAPNUMBER : " + n1);

        for(int i = 0; i < this.hauteur; i++){
            for(int j = 0; j < this.largeur; j++){
                if(this.matrice[i][j] == n1){
                    int[] actualpositon = {i , j};
                    int[] voidposition = voidAround(actualpositon);
                    if(voidposition != null){
                        swap(actualpositon, voidposition);
                        upCpt();
                        return;
                    }
                    
                }
            }
        }


    }

    /**
     * Increment cpt
     */
    public void upCpt(){
        cpt++;
        System.out.println("Nombre de coups : " + cpt);
        if(main.launcher != null) main.launcher.upTitle(cpt);
        try{
            if(playerhaswin())main.Close();
        }catch(InterruptedException exec){

        }

    }


    /**
     * Swap les valeurs entre 2 coordonées de case en evitant de sortir de la matrice
     * @param before coordonnee de case a swap
     * @param after coordonnee de case avec QUI swap
     */
    public void swap(int[] before, int[] after){
        if (canSwap(before, after)){
            int retiens = matrice[after[0]][after[1]];
            this.matrice[after[0]][after[1]] = this.matrice[before[0]][before[1]];
            this.matrice[before[0]][before[1]] = retiens;
            fireChangement();
        }

    }

    /**
     * Change la position de la case ou est situé la valeur = -1 pour la faire bouger vers le haut tout evitant de sortir de la matrice
     */
    public void pressUp(){

        int[] voidPos = searchVoidPosition();
        if(voidPos != null && voidPos[0] > 0){
            int[] target = {voidPos[0] - 1, voidPos[1]};
            swap(voidPos, target);
            fireChangement();
        }
        upCpt();
    }

    /**
     * Change la position de la case ou est situé la valeur = -1 pour la faire bouger vers le bas tout evitant de sortir de la matrice
     */
    public void pressDown(){
        upCpt();
        int[] voidPos = searchVoidPosition();
        if(voidPos != null && voidPos[0] < this.hauteur - 1){
            int[] target = {voidPos[0]  + 1, voidPos[1]};
            swap(voidPos, target);
            fireChangement();
        }
        upCpt();
    }

    /**
     * Change la position de la case ou est situé la valeur = -1 pour la faire bouger vers la gauche tout evitant de sortir de la matrice
     */
    public void pressLeft(){
        int[] voidPos = searchVoidPosition();
        if(voidPos != null && voidPos[1] > 0){
            int[] target = {voidPos[0], voidPos[1] -1};
            swap(voidPos, target);
            fireChangement();
        }
        upCpt();
    }

     /**
     * Change la position de la case ou est situé la valeur = -1 pour la faire bouger vers la droite tout evitant de sortir de la matrice
     */
    public void pressRight(){
        int[] voidPos = searchVoidPosition();
        if(voidPos != null && voidPos[1] < this.largeur - 1){
            int[] target = {voidPos[0], voidPos[1] + 1};
            swap(voidPos, target);
            fireChangement();

        }
        upCpt();
    }


    /* ---------------------------
        ------ RENVOIE MATRICE-  -- 
        ------------------------ */

    /**
     * Renvoie la matrice sous forme de string
     */
    public String toString(){
        String s = "";
        for(int i = 0;  i < this.hauteur; i++){
            for(int j = 0; j < this.largeur; j++){
                int value = matrice[i][j];
                if(value == -1){
                    s += " ";
                }else{
                    s += value;
                }
                s += " | ";
            }
            s+= "\n";
        }
        return s;
   } 

   /**
    * Renvoie la matrice elle meme int[][]
    * @return renvoie la matrice actuelle
    */
   public int[][] getMatrice(){
        return this.matrice;
    }



}
