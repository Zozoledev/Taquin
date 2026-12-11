package view.graphic.core;

import view.graphic.core.Cell;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyAdapter;


import java.awt.*;
import java.util.*;
import controler.*;
import modele.*;
import main.main;


/**
 * VUE du programme. Représentation d'une matrice avec ses opérations.
 * @author Lavenant Riwan
 * @author Legris Yael
 * @author Renouf Jules
 * @author Mottier Enzo
 * @version 1.0
*/
public class LauncherGraphic extends JFrame implements EcouteurModele {


    /**
     * Utilisation du modele pour afficher uniquement la matrice
     */
    private Matrice modele;

    /**
     * Signaler au controller quand on appuie sur Z S Q D
     */
    private Controller controller;

    /**
     * Titre de la fenetre
     */
    private final String TITLE = "Taquin Malin - Nombre de coup : ";
    int width = 0 ;
    int height = 0;

    Container contener;

    /**
     * Liste des cellules a afficher
     */
    private ArrayList<Cell> cells;

    /**
     * CONSTRUCTEUR DE LA VUE
     * @param modele matrice de la modele a afficher
     */
    public LauncherGraphic(Matrice modele){
        this.modele = modele;
        modele.ajoutEcouteur(this);
        cells = new ArrayList<Cell>();
        this.controller = new Controller(modele);
    }

    /**
     * Lance le visuel 
     */
    public void Start(){
        SwingUtilities.invokeLater(() -> {
            Init();
        });   
    }


    private void Init(){
        width = modele.getMatrice()[0].length;
        height = modele.getMatrice().length;

        Cell.CELL_SIZE = 750 / width;
        Cell.CELL_FONTSIZE = 500 / width;
    

        contener = getContentPane();
        upTitle(0);
        setSize(height * Cell.CELL_SIZE, Cell.CELL_SIZE *width);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        setLayout(null);

        InitGrid(); 


        InitKeyListener();
    }

    /**
     * Le listener des touche du clavier qui va appeller le controller des que la fenetre detecte les touches Z Q S D pour bouger la case vide ou echap pour partir de la fenetre
     */
    public void InitKeyListener(){
        this.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){
                int keyCode = e.getKeyCode();
                switch (keyCode){
                    case KeyEvent.VK_Z:
                        System.out.println("appuie sur z");
                        controller.pressUp();
                        break;
                    case KeyEvent.VK_Q:
                        controller.pressLeft();
                        break;
                    case KeyEvent.VK_S:
                        controller.pressDown();
                        break;
                    case KeyEvent.VK_D:
                        controller.pressRight();
                        break;
                    case KeyEvent.VK_ESCAPE:
                        try{
                            main.Close();
                        }catch(InterruptedException exec){

                        }
                        
                        break;}

                    
            }
        });
        //this.setFocusable(true);
    }

    /**
     * Change le titre de la fenetre en rajoutant le nombre d'essai de lutilsateur
     * @param n le nombre d'essaie de l'utilisateur
     */
    public void upTitle(int n){
        
        String title = TITLE + n;
        setTitle(title);
    }

    /**
     * Initialise la grille vers la classe Cell pour lafficher
     * 
     */
    public void InitGrid(){
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                Cell cell = new Cell(i, j, modele.getMatrice()[j][i]);
                contener.add(cell);
                cells.add(cell);
            }
        }
    }

    /**
     * Update la grid pour modifier les valeurs de la matrice avec la classe Cell
     */
    public void UpdateGrid(){
        //contener.removeAll();
        for(int i = 0; i < height; i++){
            for(int j = 0; j < width; j++){
                int num = i * width + j;
                cells.get(num).setNumber(this.modele.getMatrice()[j][i]);
            }
        }
        repaint();
    }

   /**
    * Des que le modele modifie la matrice on update la vue
    */
    @Override
    public void modeleMisAJour(Object source){
        System.out.println(source);
        UpdateGrid();
    } 

    
}