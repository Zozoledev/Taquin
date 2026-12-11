package main;

import modele.Matrice;
import java.util.*;
import java.awt.*;
import java.util.concurrent.TimeUnit;

//import core.LauncherGraphic;
import view.graphic.core.*;
import view.terminal.core.Launcher;



public class main {
    public static Matrice test;
    public static LauncherGraphic launcher;

    public static Scanner scanner;

    public static boolean end = false;

    public static void main(String[] args) throws InterruptedException{

        Start();

    }

    public static void Close()throws InterruptedException{
        System.out.print("\033[H\033[2J");
        TimeUnit.SECONDS.sleep(1);
        end = true;
        launcher.dispose();
        System.out.println("FINIS");
        System.out.println("Nombre de coup : " + test.cpt);
        System.out.println("Win : " + test.playerhaswin());
        


    }

    public static void Start()  throws InterruptedException{
        System.out.print("\033[H\033[2J");

        if( scanner == null ) scanner = new Scanner(System.in);


        int x = -1;
        while(x <= 1){
            System.out.print("Entrez la largeur du tableau : ");
            if(scanner != null && main.scanner.hasNextInt()) x = main.scanner.nextInt();
            else{
                System.out.println("\nErreur : Entrez un entier valide");
                main.scanner.next();
            }
        }

        // int y = -1;
        // while(y <= 1){
        //     System.out.print("Entrez la longueur du tableau : ");
        //     if(main.scanner.hasNextInt()) y = main.scanner.nextInt();
        //     else{
        //         System.out.println("\nErreur : Entrez un entier valide");
        //         main.scanner.next();
        //     }
        // }


        int mode = -1;
        while(mode != 0 && mode != 1){
            System.out.print("\033[H\033[2J");
            System.out.println("--- CHOISISSEZ LE MODE DE VUE ---");
            System.out.println("       Vue terminal : 0          ");
            System.out.println("       Vue Graphic 2D : 1        ");
            System.out.println("---------------------------------");
            mode = scanner.nextInt();
        }

        test = new Matrice(x, x);
        test.randomMizer();

        if(mode == 0){
            LaunchTerminal();
        }
        if(mode == 1){
            LaunchViewGrahphic();
        }
    }

    public static void LaunchTerminal()  throws InterruptedException{
        Launcher launcher = new Launcher(test.getMatrice());
        launcher.Start();
    }


    public static void LaunchViewGrahphic()  throws InterruptedException{
        launcher = new LauncherGraphic(test);
        launcher.Start();

        TimeUnit.SECONDS.sleep(1);
        int n = 0;

        while(!end && !test.playerhaswin()){
            System.out.print("QUELLE NOMBRE VOULEZ VOUS BOUGER ?? \n");
            System.out.println("Mouvement effectué : " + test.cpt + "\n");
            int nombre = -1;
            if(scanner.hasNextInt()){
                nombre = scanner.nextInt();
                if(nombre == -1) break;
            }

            if( !end) test.swapNumber(nombre);

        }
    }

}

/*
compil : javac -d "dist" src/main/main.java src/view/graphic/core/*.java src/modele/*.java src/controler/*.java

run : java -cp "dist" main.main

*/
