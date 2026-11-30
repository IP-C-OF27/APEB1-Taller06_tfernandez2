import java.util.Scanner;
import java.util.Random;

/**
 * Ejercicio 01: Dada la dinámica de juego computacional, programar una solución que genere un 
 * número entero aleatorio entre 1-N, y solicite al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar, muestre el mensaje "GAME OVER".
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio01_AdivinaNumero {  
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random rand = new Random();
        
        int numAle = rand.nextInt(21); //genera hasta 20 (n-1)
        int numAdiv = 0, intento = 1, limIntentos, intRestantes;
        
        System.out.print("------------ Pienso en un numero del 0 al 20. Adivinalo ------------"
                + "\nPrimero ingresa cuantos intentos quieres tener: ");
        limIntentos = tcl.nextInt();
        
        while (intento <= limIntentos){ 
            intRestantes = limIntentos - intento;
            System.out.print("Ahora ingresa un numero: ");
            numAdiv = tcl.nextInt();
            if (numAdiv == numAle){
                System.out.println("Adivinaste!"); 
                if (intento <= 3)
                    System.out.println("Y lo hiciste en muy pocos intentos!");
                break; 
            }
            else
                if (numAle > numAdiv)
                    System.out.println("No! Es mayor, vuelve a intentarlo. Intentos restantes: " + intRestantes);
                else
                    System.out.println("No! Es menor, vuelve a intentarlo. Intentos restantes: " + intRestantes); 
            intento++;
        }
        if (numAdiv != numAle)  
            System.out.println("GAME OVER!");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
------------ Pienso en un numero del 0 al 20. Adivinalo ------------
Primero ingresa cuantos intentos quieres tener: 5
Ahora ingresa un numero: 10
No! Es menor, vuelve a intentarlo. Intentos restantes: 4
Ahora ingresa un numero: 5
No! Es mayor, vuelve a intentarlo. Intentos restantes: 3
Ahora ingresa un numero: 7
Adivinaste!
Y lo hiciste en muy pocos intentos!
BUILD SUCCESSFUL (total time: 16 seconds)
 */