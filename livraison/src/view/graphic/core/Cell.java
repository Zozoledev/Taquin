package view.graphic.core;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import main.main;


public class Cell extends JPanel{
    /**
     * Taille d'une cellule (carré)
     */
    public static int CELL_SIZE;
    /**
     * Taille des caractere
     */
    public static int CELL_FONTSIZE;

    private int numero = 0;
    private JLabel Lbl_numero;

    /**
     * CONSTRUCTEUR DE LA CLASSE
     * @param i indice de la collone pour donnée la position horizontale de la cellule
     * @param j indice de la ligne pour donner la position verticale de la celle
     * @param n le numéro a afficher
     */
    public Cell(int i, int j, int n){
        int width = i * CELL_SIZE;
        int height = j *CELL_SIZE;

        setBounds(width,height , CELL_SIZE, CELL_SIZE);
        setBorder(BorderFactory.createLineBorder(Color.black));
        //setLayout(null);

        this.numero = n;
            Lbl_numero = new JLabel();
            Lbl_numero.setFont(new Font("Serif", Font.BOLD, CELL_FONTSIZE));
            Lbl_numero.setBounds(0, 0, width, height);
            add(Lbl_numero);
        setNumber(n);


        Lbl_numero.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){
                Lbl_numero.setForeground(Color.RED);
            }
            public void mouseExited(MouseEvent e){
                Lbl_numero.setForeground(Color.BLACK);
            }
            public void mouseClicked(MouseEvent e){
                if(main.test != null)
                    main.test.swapNumber(numero);
            }
        });


    }

    /**
     * Methode qui permet d'ajouter la valeur d'une case
     * @param num
     */
    public void setNumber(int num){
        if(Lbl_numero == null) return;
        numero = num;

        String str = (num != -1 )? num + "" : "";
        Lbl_numero.setText(str);
    }


}