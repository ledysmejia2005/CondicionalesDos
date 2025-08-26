package org.example;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.lang.invoke.StringConcatFactory;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado=new Scanner(System.in);
        Integer opcionJugador;
        String nombreJugador;
        String ciudad;
        Integer edad;
        String rojo="\u001B[31m";

        System.out.println("+++Bienvenido al juego de la oca+++");
        System.out.println("cual es tu nombre: ");
        nombreJugador=leerTeclado.nextLine();

        System.out.println("Donde vives: ");
        ciudad=leerTeclado.nextLine();

        System.out.println("cual es tu edad");
        edad=leerTeclado.nextInt();

        //RUTINA PARA VALIDAR SI EL JUGADOR ES MAYOR DE 15 AÑOS.
        //SI ES MENOR NO PUEDE JUGAR.

        if (edad>= 15){
            System.out.println("BIENVENIDO VAMOS A JUGAR ");
            System.out.println("Preparate: ");
            System.out.println("Digita tu opcion de juego: ");
            opcionJugador=leerTeclado.nextInt();
            System.out.println("Elegiste: "+opcionJugador);
            if(opcionJugador==1){
                System.out.println("tu elección es PIEDRA🌑 ");
            }
            else if(opcionJugador==2){
                System.out.println("tu elección es PAPEL📄  ");
            }
            else if(opcionJugador==3){
                System.out.println("tu elección es TIJERA ✂ ");
            }
            else{
                System.out.println("elección INVALIDA❌✖  ");
            }
        }else {
            System.out.println("Lo siento no puedes jugar");

        }

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}